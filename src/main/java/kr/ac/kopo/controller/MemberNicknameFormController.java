package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 닉네임 변경 화면 보여 주기 (로그인 확인은 DispatcherServlet이 먼저 한다)
 * 최근 7일 안에 닉네임을 바꿨으면 화면 대신 알림을 띄우고 내 정보로 돌려보낸다
 */
public class MemberNicknameFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. 1주일 안에 바꾼 적이 있는지 확인 (있으면 다시 바꿀 수 있는 날짜가, 없으면 null이 돌아온다)
		MemberService memberService = new MemberServiceImpl();
		String nextDate = memberService.getNicknameNextDate(loginUser.getId());

		if(nextDate != null) {
			request.setAttribute("msg", "닉네임은 1주일에 한 번만 바꿀 수 있습니다. (" + nextDate + " 이후에 바꿀 수 있습니다)");
			return "/member/nickname.jsp";
		}

		return "/member/nicknameForm.jsp";
	}
}
