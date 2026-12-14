package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.alarm.service.AlarmService;
import kr.ac.kopo.alarm.service.AlarmServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 알림 모두 읽음 (알림 화면에서 [모두 읽음]을 누르면 post로 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class AlarmReadAllController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. DB 수정 : 로그인한 회원의 아이디를 조건에 넣으므로 내 알림만 읽음으로 바뀐다
		AlarmService alarmService = new AlarmServiceImpl();
		alarmService.readAllAlarm(loginUser.getId());

		// 3. 알림 창(alert) 없이 알림 화면으로 redirect
		return "redirect:/alarm/list.do";
	}
}
