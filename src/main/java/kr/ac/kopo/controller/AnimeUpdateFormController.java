package kr.ac.kopo.controller;

import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.anime.service.AnimeService;
import kr.ac.kopo.anime.service.AnimeServiceImpl;
import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.AnimeCode;

/**
 * 애니 정보 수정 화면 (애니 상세의 [정보 수정]을 누르면 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class AnimeUpdateFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 관리자인지 확인 (버튼을 숨긴 것과 별개로 서버에서 다시 확인)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			return "/anime/result.jsp";
		}

		// 2. 파라미터 추출 (수정할 애니 번호)
		int no = toNumber(request.getParameter("no"));

		// 3. 애니 조회 : 없는 번호이면 '찾을 수 없습니다' 안내 후 애니 목록으로
		AnimeService animeService = new AnimeServiceImpl();
		AnimeVO anime = animeService.getAnimeByNo(no);

		if(anime == null) {
			return "/anime/notFound.jsp";
		}

		// 4. 장르 체크박스에 미리 체크해 둘 장르
		//    저장된 장르 '판타지/SF, 액션, 드라마'를 ', '로 나눠서 Map에 (장르 이름 → "checked")로 담는다
		//    JSP에서 genreChecked[장르]로 꺼내면 저장된 장르는 "checked", 아닌 장르는 빈 값이 나온다
		Map<String, String> genreChecked = new HashMap<>();
		if(anime.getGenre() != null) {
			String[] genres = anime.getGenre().split(", ");
			for(int i = 0; i < genres.length; i++) {
				genreChecked.put(genres[i], "checked");
			}
		}

		// 5. 공유영역 등록
		request.setAttribute("anime", anime);
		request.setAttribute("genreChecked", genreChecked);
		request.setAttribute("genreList", AnimeCode.GENRES);
		request.setAttribute("gradeList", AnimeCode.GRADES);

		// 6. 등록과 수정이 같이 쓰는 입력 화면으로 (anime가 있으므로 기존 정보를 채운 수정 화면)
		return "/anime/writeForm.jsp";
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
