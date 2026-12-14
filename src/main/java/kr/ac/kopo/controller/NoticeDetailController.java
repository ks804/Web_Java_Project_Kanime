package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.notice.vo.NoticeVO;

/**
 * 공지 내용 보기 (detail.do?no=3)
 * 로그인하지 않아도 볼 수 있다
 * 없는 공지 번호이거나 번호가 숫자가 아니면 공지 목록으로 보낸다
 */
public class NoticeDetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 요청 URL에서 공지 번호 추출
		//    번호가 없거나 숫자가 아니면 0으로 둔다 (0번 공지는 없으므로 아래 3번에서 목록으로 간다)
		int no = 0;
		try {
			no = Integer.parseInt(request.getParameter("no"));
		} catch(NumberFormatException e) {
			no = 0;
		}

		// 2. DB(t_notice)에서 공지 조회
		NoticeService noticeService = new NoticeServiceImpl();
		NoticeVO notice = noticeService.getNoticeByNo(no);

		// 3. 없는 공지이면 알림 없이 공지 목록으로 redirect
		if(notice == null) {
			return "redirect:/notice/list.do";
		}

		// 4. 공유영역에 조회된 공지 등록
		request.setAttribute("notice", notice);

		return "/notice/detail.jsp";
	}
}
