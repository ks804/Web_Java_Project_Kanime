package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.AnimeCode;

/**
 * 애니 등록 화면 (애니 목록의 [애니 등록]을 누르면 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class AnimeWriteFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 관리자인지 확인 (버튼을 숨긴 것과 별개로 서버에서 다시 확인)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			return "/anime/result.jsp";
		}

		// 2. 장르 체크박스와 등급 선택칸에 보여 줄 목록
		request.setAttribute("genreList", AnimeCode.GENRES);
		request.setAttribute("gradeList", AnimeCode.GRADES);

		// 3. 등록과 수정이 같이 쓰는 입력 화면으로 (anime를 담지 않았으므로 빈 입력칸 = 등록)
		return "/anime/writeForm.jsp";
	}
}
