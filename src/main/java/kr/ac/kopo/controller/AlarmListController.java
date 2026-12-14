package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.alarm.service.AlarmService;
import kr.ac.kopo.alarm.service.AlarmServiceImpl;
import kr.ac.kopo.alarm.vo.AlarmVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 알림 화면 : 내가 받은 알림 목록 (최신순)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class AlarmListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. DB(t_alarm)에서 내가 받은 알림만 조회
		AlarmService alarmService = new AlarmServiceImpl();
		List<AlarmVO> alarmList = alarmService.getAlarmList(loginUser.getId());

		// 3. 공유영역 등록
		request.setAttribute("alarmList", alarmList);

		return "/alarm/list.jsp";
	}
}
