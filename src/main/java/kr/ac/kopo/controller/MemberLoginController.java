package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 로그인 처리
 * 아이디·비밀번호가 맞으면 회원 정보를 세션에 저장하고, 틀리면 로그인 화면으로 돌아간다
 */
public class MemberLoginController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 파라미터 추출
		String id       = request.getParameter("id");
		String password = request.getParameter("password");

		// 2. 빈칸 확인
		if(id == null || id.equals("") || password == null || password.equals("")) {
			request.setAttribute("errorMsg", "아이디와 비밀번호를 입력해 주세요.");
			return "/member/loginForm.jsp";
		}

		// 3. 아이디·비밀번호가 둘 다 맞는 회원 찾기 (없으면 null)
		MemberService memberService = new MemberServiceImpl();
		MemberVO loginUser = memberService.login(id, password);

		if(loginUser == null) {
			request.setAttribute("errorMsg", "아이디 또는 비밀번호가 일치하지 않습니다.");
			return "/member/loginForm.jsp";
		}

		// 4. 로그인 성공 : 세션 번호를 새 번호로 바꾼 뒤(로그인 전 세션 번호를 노린 공격을 막는다)
		//    회원 정보(비밀번호 제외)를 세션에 "loginUser"라는 이름으로 저장
		HttpSession session = request.getSession();
		request.changeSessionId();
		session.setAttribute("loginUser", loginUser);

		return "/member/login.jsp";
	}
}
