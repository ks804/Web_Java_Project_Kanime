package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.anime.service.AnimeService;
import kr.ac.kopo.anime.service.AnimeServiceImpl;
import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.AnimeCode;

/**
 * 애니 등록 처리 (등록 화면에서 post로 보낸다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class AnimeWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 관리자인지 확인 (등록 화면을 거치지 않고 바로 보낸 요청도 여기서 막는다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			return "/anime/result.jsp";
		}

		// 2. 파라미터 추출 (제목, 장르, 등급, 줄거리, 포스터 파일명)
		//    장르는 체크박스라서 고른 값이 여러 개 온다 → getParameterValues로 받아 '액션, 드라마'처럼 이어 붙인다
		String title  = toText(request.getParameter("title"));
		String genre  = AnimeCode.joinGenre(request.getParameterValues("genre"));
		String grade  = request.getParameter("grade");
		String story  = toText(request.getParameter("story"));
		String poster = toText(request.getParameter("poster"));

		// 3. 입력 확인
		//    제목·장르·등급은 꼭 입력하고, 줄거리·포스터 파일명은 비워도 된다
		//    (글자 수는 DB 칸 크기에 맞췄다. 한글은 한 글자가 3바이트라서 story 1000바이트 → 300자)
		String errorMsg = null;
		if(title.equals("")) {
			errorMsg = "제목을 입력해 주세요.";
		} else if(title.length() > 100) {
			errorMsg = "제목은 100자까지 쓸 수 있습니다.";
		} else if(genre.equals("")) {
			errorMsg = "장르를 하나 이상 골라 주세요.";
		} else if(!AnimeCode.isGrade(grade)) {
			errorMsg = "등급을 골라 주세요.";
		} else if(story.length() > 300) {
			errorMsg = "줄거리는 300자까지 쓸 수 있습니다.";
		} else if(poster.length() > 100) {
			errorMsg = "포스터 파일명은 100자까지 쓸 수 있습니다.";
		} else if(poster.contains("/") || poster.contains("\\")) {
			// 포스터는 images 폴더 바로 안에 있는 파일이라서 폴더 경로(/, \)는 받지 않는다
			errorMsg = "포스터는 images 폴더 안의 파일명만 입력해 주세요. (예: 귀멸의 칼날.jpg)";
		}

		// 문제가 있으면 저장하지 않고, 안내 후 등록 화면으로 돌아간다 (뒤로 가기라서 입력했던 내용이 남는다)
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/anime/writeError.jsp";
		}

		// 4. 애니 만들기 (줄거리·포스터를 비우면 빈 문자열이 되고, Oracle은 빈 문자열을 null로 저장한다)
		AnimeVO anime = new AnimeVO();
		anime.setTitle(title);
		anime.setGenre(genre);
		anime.setGrade(grade);
		anime.setStory(story);
		anime.setPoster(poster);

		// 5. DB 저장 : Service가 시퀀스에서 새 번호를 받아 anime에 넣은 뒤 저장한다
		AnimeService animeService = new AnimeServiceImpl();
		animeService.addAnime(anime);

		// 6. 알림 없이 새로 등록한 애니의 상세 화면으로 redirect
		return "redirect:/anime/detail.do?no=" + anime.getNo();
	}

	// 값이 없으면 빈 문자열로 바꾸고, 줄바꿈 \r\n을 \n으로 바꾼 뒤 앞뒤 공백을 지운다
	private String toText(String value) {
		if(value == null) {
			return "";
		}
		return value.replace("\r\n", "\n").trim();
	}
}
