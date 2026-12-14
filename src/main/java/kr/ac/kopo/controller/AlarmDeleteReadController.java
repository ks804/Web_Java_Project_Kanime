package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.alarm.service.AlarmService;
import kr.ac.kopo.alarm.service.AlarmServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 읽은 알림 지우기 (알림 화면에서 [읽은 알림 지우기]를 누르고 확인 창에서 [확인]을 누르면 post로 온다)
 * 읽지 않은 알림은 남는다
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class AlarmDeleteReadController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. DB 삭제 : 로그인한 회원의 아이디를 조건에 넣으므로 내 알림 중 읽은 것만 지워진다
		AlarmService alarmService = new AlarmServiceImpl();
		alarmService.removeReadAlarm(loginUser.getId());

		// 3. 알림 창(alert) 없이 알림 화면으로 redirect
		return "redirect:/alarm/list.do";
	}
}
