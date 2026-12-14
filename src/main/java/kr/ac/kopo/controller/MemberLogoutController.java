package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * 로그아웃 처리
 * 세션을 없애서 저장된 로그인 정보(loginUser)를 지운다
 */
public class MemberLogoutController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 세션 없애기 (세션에 저장된 loginUser도 같이 지워진다)
		HttpSession session = request.getSession();
		session.invalidate();

		// 2. 별도 화면 없이 메인(/)으로 redirect
		return "redirect:/";
	}
}
