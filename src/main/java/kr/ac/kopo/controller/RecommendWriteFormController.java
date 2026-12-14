package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 추천 글 작성 화면
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class RecommendWriteFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 로그인한 회원이면 누구나 쓸 수 있으므로 확인할 것이 없다 (recommend가 없어서 빈 입력 화면이 된다)
		return "/recommend/writeForm.jsp";
	}
}
