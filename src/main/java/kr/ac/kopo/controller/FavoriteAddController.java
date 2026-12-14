package kr.ac.kopo.controller;

import java.net.URLEncoder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.anime.service.AnimeService;
import kr.ac.kopo.anime.service.AnimeServiceImpl;
import kr.ac.kopo.favorite.service.FavoriteService;
import kr.ac.kopo.favorite.service.FavoriteServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 최애 애니 추가 (고르기 화면의 검색 결과에서 [추가]를 누르면 post로 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 한 회원은 5개까지 고를 수 있다
 */
public class FavoriteAddController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 파라미터 추출 (고를 애니 번호, 돌아가서 다시 보여 줄 검색어)
		int animeNo = toNumber(request.getParameter("animeNo"));
		String keyword = request.getParameter("keyword");
		if(keyword == null) {
			keyword = "";
		}

		// 처리가 끝나면 보던 검색 결과가 그대로 보이게 검색어를 붙여서 고르기 화면으로 돌아간다
		// (주소에 한글 검색어를 넣으려면 URLEncoder로 %EA%B7%80 같은 모양으로 바꿔야 한다)
		String backUrl = "/favorite/form.do?keyword=" + URLEncoder.encode(keyword.trim(), "utf-8");

		// 2. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");
		String id = loginUser.getId();

		// 3. 추가할 수 있는지 확인
		//    없는 애니, 이미 고른 애니, 이미 5개를 고른 경우에는 추가하지 않고 알림 후 고르기 화면으로
		AnimeService animeService = new AnimeServiceImpl();
		FavoriteService favoriteService = new FavoriteServiceImpl();

		String msg = null;
		if(animeService.getAnimeByNo(animeNo) == null) {
			msg = "해당 애니메이션을 찾을 수 없습니다.";
		} else if(favoriteService.isFavorite(id, animeNo)) {
			msg = "이미 최애 애니로 고른 애니입니다.";
		} else if(favoriteService.getFavoriteCount(id) >= 5) {
			msg = "최애 애니는 5개까지 고를 수 있습니다. 하나를 뺀 뒤 추가해 주세요.";
		}

		if(msg != null) {
			request.setAttribute("msg", msg);
			request.setAttribute("url", backUrl);
			return "/favorite/result.jsp";
		}

		// 4. DB 저장 (번호가 고른 순서가 된다)
		favoriteService.addFavorite(id, animeNo);

		// 5. 알림 없이 고르기 화면으로 redirect
		return "redirect:" + backUrl;
	}

	// 숫자가 아니거나 없으면 0 (0번 애니는 없다)
	private int toNumber(String value) {
		try {
			return Integer.parseInt(value);
		} catch(NumberFormatException e) {
			return 0;
		}
	}
}
