package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.BannerColor;

/**
 * 프로필 꾸미기 화면 (내 정보 화면에서 [프로필 꾸미기]를 누르면 온다) (F-27)
 * 지금 프로필 사진·배너 사진·배너 색을 채워서 보여 준다
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class MemberProfileEditFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. 지금 프로필 조회 (세션의 loginUser에는 프로필이 없어서 DB에서 다시 꺼낸다)
		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMemberById(loginUser.getId());

		// 3. 공유영역 등록 (배너 색 8개와 화면에 보여 줄 이름 8개도 같이 담는다)
		request.setAttribute("member", member);
		request.setAttribute("colorList", BannerColor.COLORS);
		request.setAttribute("colorNameList", BannerColor.NAMES);

		return "/member/profileEditForm.jsp";
	}
}
