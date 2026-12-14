package kr.ac.kopo.controller;

import java.net.URLEncoder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.favorite.service.FavoriteService;
import kr.ac.kopo.favorite.service.FavoriteServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 최애 애니 빼기 (고르기 화면의 내 최애 애니에서 [빼기]를 누르면 post로 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class FavoriteDeleteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 파라미터 추출 (뺄 애니 번호, 돌아가서 다시 보여 줄 검색어)
		int animeNo = toNumber(request.getParameter("animeNo"));
		String keyword = request.getParameter("keyword");
		if(keyword == null) {
			keyword = "";
		}

		// 2. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 3. DB 삭제 : 로그인한 회원의 아이디를 조건에 넣어서 지우므로 내 최애만 빠진다
		//    (이미 빠진 애니이면 지워지는 줄이 없을 뿐 오류는 나지 않는다)
		FavoriteService favoriteService = new FavoriteServiceImpl();
		favoriteService.removeFavorite(loginUser.getId(), animeNo);

		// 4. 알림 없이 고르기 화면으로 redirect (보던 검색 결과가 그대로 보이게 검색어를 붙인다)
		return "redirect:/favorite/form.do?keyword=" + URLEncoder.encode(keyword.trim(), "utf-8");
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
