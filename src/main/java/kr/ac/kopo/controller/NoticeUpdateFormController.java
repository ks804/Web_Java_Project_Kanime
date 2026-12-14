package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.notice.vo.NoticeVO;

/**
 * 공지 수정 화면 (updateForm.do?no=3)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class NoticeUpdateFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 관리자인지 확인 (버튼을 숨긴 것과 별개로 서버에서 다시 확인)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			return "/notice/result.jsp";
		}

		// 2. 파라미터 추출 (공지 번호)
		int no = toNumber(request.getParameter("no"));

		// 3. 공지 조회 : 없는 번호이면 공지 목록으로 redirect
		NoticeService noticeService = new NoticeServiceImpl();
		NoticeVO notice = noticeService.getNoticeByNo(no);

		if(notice == null) {
			return "redirect:/notice/list.do";
		}

		// 4. 입력칸에 기존 제목·내용을 채우려고 공유영역에 등록 (notice가 있으면 입력 화면이 '수정'이 된다)
		request.setAttribute("notice", notice);

		return "/notice/writeForm.jsp";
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
