package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 회원 탈퇴 화면 보여 주기 (로그인 확인은 DispatcherServlet이 먼저 한다)
 * 관리자는 탈퇴할 수 없어서 알림 후 내 정보로 돌려보낸다
 */
public class MemberWithdrawFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. 관리자는 탈퇴할 수 없다 (공지를 관리할 사람이 없어지지 않게)
		//    내 정보 화면에서 관리자에게는 탈퇴 링크를 보여 주지 않지만,
		//    주소로 바로 들어올 수도 있어서 여기서 다시 확인한다
		if("A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "관리자 계정은 탈퇴할 수 없습니다.");
			request.setAttribute("url", "/member/myInfo.do");
			return "/member/withdraw.jsp";
		}

		return "/member/withdrawForm.jsp";
	}
}
