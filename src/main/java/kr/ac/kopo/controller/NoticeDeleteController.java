package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;

/**
 * 공지 삭제 처리 (delete.do?no=3, 공지 내용 화면에서 확인 창의 [확인]을 누르면 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class NoticeDeleteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 관리자인지 확인 (주소를 직접 입력한 요청도 여기서 막는다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			return "/notice/result.jsp";
		}

		// 2. 파라미터 추출 (공지 번호)
		int no = toNumber(request.getParameter("no"));

		// 3. DB 삭제 (없는 번호이면 지워지는 줄이 없을 뿐 오류는 나지 않는다)
		NoticeService noticeService = new NoticeServiceImpl();
		noticeService.removeNotice(no);

		// 4. 알림 없이 공지 목록으로 redirect
		return "redirect:/notice/list.do";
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
