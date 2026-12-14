package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 닉네임 변경 처리 (로그인 확인은 DispatcherServlet이 먼저 한다)
 * 입력값에 문제가 있으면 안내 문구를 담아 변경 화면으로 돌아간다
 */
public class MemberNicknameController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. 1주일 안에 바꾼 적이 있으면 바꾸지 않는다
		//    (변경 화면을 거치지 않고 주소로 바로 요청할 수도 있어서 여기서 다시 확인한다)
		MemberService memberService = new MemberServiceImpl();
		String nextDate = memberService.getNicknameNextDate(loginUser.getId());

		if(nextDate != null) {
			request.setAttribute("msg", "닉네임은 1주일에 한 번만 바꿀 수 있습니다. (" + nextDate + " 이후에 바꿀 수 있습니다)");
			return "/member/nickname.jsp";
		}

		// 3. 파라미터 추출
		String nickname = request.getParameter("nickname");

		// 4. 입력값 확인 : 회원가입과 같은 규칙 + 지금 닉네임과 같은지 (문제가 있으면 errorMsg에 안내 문구를 담는다)
		String errorMsg = null;

		if(nickname == null || nickname.trim().equals("")) {
			errorMsg = "새 닉네임을 입력해 주세요.";
		} else if(nickname.length() < 2 || nickname.length() > 12) {
			errorMsg = "닉네임은 2~12자로 입력해 주세요.";
		} else if(nickname.contains("관리자")) {		// 댓글에서 진짜 관리자('관리자'로 표시)와 헷갈리지 않게 막는다
			errorMsg = "사용할 수 없는 닉네임입니다.";
		} else if(nickname.equals(loginUser.getNickname())) {
			errorMsg = "지금 쓰고 있는 닉네임과 같습니다.";
		} else if(memberService.getMemberByNickname(nickname) != null) {
			errorMsg = "이미 사용 중인 닉네임입니다.";
		}

		// 5. 문제가 있으면 변경 화면으로 돌아간다 (입력했던 닉네임은 화면에서 다시 채운다)
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/member/nicknameForm.jsp";
		}

		// 6. DB 수정 (닉네임과 바꾼 날짜)
		MemberVO member = new MemberVO();
		member.setId(loginUser.getId());
		member.setNickname(nickname);

		memberService.modifyNickname(member);

		// 7. 세션에 저장된 회원 정보의 닉네임도 바꾼다 (그래야 상단 메뉴의 '닉네임님'이 바로 바뀐다)
		loginUser.setNickname(nickname);
		session.setAttribute("loginUser", loginUser);

		request.setAttribute("msg", "닉네임이 변경되었습니다.");
		return "/member/nickname.jsp";
	}
}
