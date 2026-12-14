package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 회원가입 처리
 * 입력값에 문제가 있으면 안내 문구를 담아 가입 화면으로 돌아간다
 */
public class MemberJoinController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 파라미터 추출
		String id            = request.getParameter("id");
		String password      = request.getParameter("password");
		String passwordCheck = request.getParameter("passwordCheck");
		String nickname      = request.getParameter("nickname");
		String agree         = request.getParameter("agree");		// 체크하지 않으면 null

		// 2. 입력값 확인 (문제가 있으면 errorMsg에 안내 문구를 담는다)
		MemberService memberService = new MemberServiceImpl();
		String errorMsg = null;

		if(agree == null) {
			errorMsg = "개인정보 수집·이용에 동의해 주세요.";
		} else if(id == null || id.equals("") || password == null || password.equals("")
				|| passwordCheck == null || passwordCheck.equals("")
				|| nickname == null || nickname.trim().equals("")) {
			errorMsg = "모든 항목을 입력해 주세요.";
		} else if(!id.matches("[a-zA-Z0-9]{4,12}")) {		// 영문 대소문자·숫자만 4~12자
			errorMsg = "아이디는 영문과 숫자로 4~12자를 입력해 주세요.";
		} else if(nickname.length() < 2 || nickname.length() > 12) {
			errorMsg = "닉네임은 2~12자로 입력해 주세요.";
		} else if(nickname.contains("관리자")) {		// 댓글에서 진짜 관리자('관리자'로 표시)와 헷갈리지 않게 막는다
			errorMsg = "사용할 수 없는 닉네임입니다.";
		} else if(password.length() < 4 || password.length() > 20) {
			errorMsg = "비밀번호는 4~20자로 입력해 주세요.";
		} else if(!password.equals(passwordCheck)) {
			errorMsg = "비밀번호와 비밀번호 확인이 다릅니다.";
		} else if(memberService.getMemberById(id) != null) {
			errorMsg = "이미 사용 중인 아이디입니다.";
		} else if(memberService.getMemberByNickname(nickname) != null) {
			errorMsg = "이미 사용 중인 닉네임입니다.";
		}

		// 3. 문제가 있으면 가입 화면으로 돌아간다 (입력했던 아이디·닉네임은 화면에서 다시 채운다)
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/member/joinForm.jsp";
		}

		// 4. DB 저장 (role은 DB 기본값 'U'로 들어간다)
		MemberVO member = new MemberVO();
		member.setId(id);
		member.setPassword(password);
		member.setNickname(nickname);

		memberService.addMember(member);

		return "/member/join.jsp";
	}
}
