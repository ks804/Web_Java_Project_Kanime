package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.notice.vo.NoticeVO;

/**
 * 공지 수정 처리 (수정 화면에서 post로 보낸다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class NoticeUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 관리자인지 확인 (수정 화면을 거치지 않고 바로 보낸 요청도 여기서 막는다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			return "/notice/result.jsp";
		}

		// 2. 파라미터 추출 (공지 번호, 새 제목, 새 내용)
		int no = toNumber(request.getParameter("no"));
		String title = request.getParameter("title");
		String content = request.getParameter("content");

		// 3. 공지 조회 : 그 사이 지워졌거나 없는 번호이면 공지 목록으로 redirect
		NoticeService noticeService = new NoticeServiceImpl();
		NoticeVO notice = noticeService.getNoticeByNo(no);

		if(notice == null) {
			return "redirect:/notice/list.do";
		}

		// 4. 입력 확인 (공지 작성과 같은 규칙)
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

		// 문제가 있으면 저장하지 않고, 안내 후 수정 화면으로 돌아간다 (뒤로 가기라서 고치던 내용이 남는다)
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/notice/writeError.jsp";
		}

		// 5. DB 수정 (제목·내용과 수정일. 작성자와 작성일은 그대로 둔다)
		notice.setTitle(title);
		notice.setContent(content);
		noticeService.modifyNotice(notice);

		// 6. 알림 없이 그 공지의 내용 화면으로 redirect ('· 수정됨'이 붙어 보인다)
		return "redirect:/notice/detail.do?no=" + no;
	}

	// 숫자가 아니거나 없으면 0 (0번 공지는 없다)
	private int toNumber(String value) {
		try {
			return Integer.parseInt(value);
		} catch(NumberFormatException e) {
			return 0;
		}
	}
}
