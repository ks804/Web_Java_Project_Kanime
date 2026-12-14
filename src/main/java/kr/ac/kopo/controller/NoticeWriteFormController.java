package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 공지 작성 화면
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class NoticeWriteFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 관리자인지 확인 (버튼을 숨긴 것과 별개로 서버에서 다시 확인)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			return "/notice/result.jsp";
		}

		// 2. 작성과 수정이 같이 쓰는 입력 화면으로 (notice를 담지 않았으므로 빈 입력칸 = 작성)
		return "/notice/writeForm.jsp";
	}
}
