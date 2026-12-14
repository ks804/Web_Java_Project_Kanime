package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.alarm.service.AlarmService;
import kr.ac.kopo.alarm.service.AlarmServiceImpl;
import kr.ac.kopo.alarm.vo.AlarmVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 알림 하나 읽기 (알림 화면에서 알림 문구를 누르면 온다)
 * 그 알림을 읽음으로 바꾸고, 알림이 가리키는 화면(답글이 달린 애니 상세, 새 공지)으로 이동한다
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class AlarmReadController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 파라미터 추출 (알림 번호)
		int no = toNumber(request.getParameter("no"));

		// 2. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 3. 알림 조회
		AlarmService alarmService = new AlarmServiceImpl();
		AlarmVO alarm = alarmService.getAlarmByNo(no);

		// 4. 없는 알림(이미 지웠거나, 답글·공지가 지워져서 같이 지워진 알림)이거나
		//    다른 회원의 알림이면 읽음으로 바꾸지 않고 알림 화면으로 돌아간다
		if(alarm == null || !alarm.getMemberId().equals(loginUser.getId())) {
			return "redirect:/alarm/list.do";
		}

		// 5. 읽음으로 바꾸기
		alarmService.readAlarm(no);

		// 6. 알림 창(alert) 없이 알림이 가리키는 화면으로 redirect
		//    link는 알림을 만들 때 저장한 주소다 ("/anime/detail.do?no=3#comment15", "/notice/detail.do?no=2")
		return "redirect:" + alarm.getLink();
	}

	// 숫자가 아니거나 없으면 0 (0번 알림은 없다)
	private int toNumber(String value) {
		try {
			return Integer.parseInt(value);
		} catch(NumberFormatException e) {
			return 0;
		}
	}
}
