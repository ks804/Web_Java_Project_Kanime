package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.alarm.service.AlarmService;
import kr.ac.kopo.alarm.service.AlarmServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.notice.vo.NoticeVO;

/**
 * 공지 작성 처리 (작성 화면에서 post로 보낸다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class NoticeWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 관리자인지 확인 (작성 화면을 거치지 않고 바로 보낸 요청도 여기서 막는다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			return "/notice/result.jsp";
		}

		// 2. 파라미터 추출 (제목, 내용)
		String title = request.getParameter("title");
		String content = request.getParameter("content");

		// 3. 입력 확인
		//    앞뒤 공백은 지우고, 내용의 줄바꿈 \r\n(2글자)은 \n(1글자)으로 바꿔서 입력칸의 1000자 제한과 맞춘다
		if(title != null) {
			title = title.trim();
		}
		if(content != null) {
			content = content.replace("\r\n", "\n").trim();
		}

		String errorMsg = null;
		if(title == null || title.equals("") || content == null || content.equals("")) {
			errorMsg = "제목과 내용을 입력해 주세요.";
		} else if(title.length() > 100) {
			errorMsg = "제목은 100자까지 쓸 수 있습니다.";
		} else if(content.length() > 1000) {
			errorMsg = "내용은 1000자까지 쓸 수 있습니다.";
		}

		// 문제가 있으면 저장하지 않고, 안내 후 작성 화면으로 돌아간다 (뒤로 가기라서 입력했던 내용이 남는다)
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/notice/writeError.jsp";
		}

		// 4. 작성자는 입력받지 않고 로그인한 관리자의 아이디로 정한다
		NoticeVO notice = new NoticeVO();
		notice.setTitle(title);
		notice.setContent(content);
		notice.setWriter(loginUser.getId());

		// 5. DB 저장 (저장하면서 새 공지 번호가 notice에 들어간다)
		NoticeService noticeService = new NoticeServiceImpl();
		noticeService.addNotice(notice);

		// 6. 공지 알림 (F-26) : 공지를 쓴 관리자를 뺀 모든 회원에게 알림을 남긴다
		//    새 공지일 때만 보내고, 공지를 고칠 때는 보내지 않는다
		AlarmService alarmService = new AlarmServiceImpl();
		alarmService.addNoticeAlarm(notice.getNo(), "새 공지: " + title,
				"/notice/detail.do?no=" + notice.getNo(), loginUser.getId());

		// 7. 알림 창(alert) 없이 공지 목록으로 redirect (새 공지가 맨 위에 보인다)
		return "redirect:/notice/list.do";
	}
}
