package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.anime.service.AnimeService;
import kr.ac.kopo.anime.service.AnimeServiceImpl;
import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.util.AnimeCode;

/**
 * 애니 목록 (사이트의 메인 화면) + 검색·필터
 * 로그인하지 않아도 볼 수 있다
 * 검색어·장르·등급을 하나도 입력하지 않으면 전체 목록, 하나라도 입력하면 조건에 모두 맞는 애니만 보여 준다
 */
public class AnimeListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 파라미터 추출 (검색어, 장르, 등급 : 모두 입력하지 않아도 된다)
		//    앞뒤 공백을 지우고, 비어 있으면 null로 바꿔서 '조건 없음'으로 본다
		String keyword = emptyToNull(request.getParameter("keyword"));
		String genre   = emptyToNull(request.getParameter("genre"));
		String grade   = emptyToNull(request.getParameter("grade"));

		// 2. 조건이 하나도 없으면 전체 목록, 하나라도 있으면 검색 (둘 다 댓글 수 포함, 등록한 순서대로)
		AnimeService animeService = new AnimeServiceImpl();
		List<AnimeVO> animeList = null;

		if(keyword == null && genre == null && grade == null) {
			animeList = animeService.getAnimeList();
		} else {
			animeList = animeService.searchAnimeList(keyword, genre, grade);
		}

		// 3. 공유영역 등록
		//    장르·등급 선택칸에 보여 줄 목록은 애니 등록·수정 화면과 같이 쓰려고 AnimeCode에 적어 두었다
		request.setAttribute("animeList", animeList);
		request.setAttribute("genreList", AnimeCode.GENRES);
		request.setAttribute("gradeList", AnimeCode.GRADES);

		return "/anime/list.jsp";
	}

	// 값이 없거나 공백뿐이면 null을, 아니면 앞뒤 공백을 지운 값을 돌려준다
	private String emptyToNull(String value) {
		if(value == null || value.trim().equals("")) {
			return null;
		}
		return value.trim();
	}
}
