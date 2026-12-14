package kr.ac.kopo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.anime.service.AnimeService;
import kr.ac.kopo.anime.service.AnimeServiceImpl;
import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.favorite.service.FavoriteService;
import kr.ac.kopo.favorite.service.FavoriteServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 최애 애니 고르기 화면 (내 정보의 [최애 애니 고르기]를 누르면 온다)
 * 위에는 지금 고른 최애 애니, 아래에는 검색 결과를 보여 준다
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class FavoriteFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. 파라미터 추출 (검색어 : 없거나 공백뿐이면 검색하지 않는다)
		String keyword = request.getParameter("keyword");
		if(keyword == null) {
			keyword = "";
		}
		keyword = keyword.trim();

		// 3. 내 최애 애니 목록 (고른 순서대로)
		FavoriteService favoriteService = new FavoriteServiceImpl();
		List<AnimeVO> favoriteList = favoriteService.getFavoriteList(loginUser.getId());

		// 4. 내가 고른 애니 번호를 Map에 담는다 (애니 번호 → "Y")
		//    JSP에서 favoriteMap[애니 번호]가 비어 있지 않으면 이미 고른 애니라서 [추가] 대신 '고름'을 보여 준다
		Map<Integer, String> favoriteMap = new HashMap<>();
		for(int i = 0; i < favoriteList.size(); i++) {
			favoriteMap.put(favoriteList.get(i).getNo(), "Y");
		}

		// 5. 검색어가 있으면 애니를 찾는다 (애니 목록의 검색을 그대로 쓴다 : 제목·장르에 검색어가 들어 있는 애니)
		List<AnimeVO> searchList = null;
		if(!keyword.equals("")) {
			AnimeService animeService = new AnimeServiceImpl();
			searchList = animeService.searchAnimeList(keyword, null, null);
		}

		// 6. 공유영역 등록
		request.setAttribute("favoriteList", favoriteList);
		request.setAttribute("favoriteCount", favoriteList.size());
		request.setAttribute("favoriteMap", favoriteMap);
		request.setAttribute("keyword", keyword);
		request.setAttribute("searchList", searchList);

		return "/favorite/form.jsp";
	}
}
