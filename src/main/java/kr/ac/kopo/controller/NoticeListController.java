package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.notice.service.NoticeService;
import kr.ac.kopo.notice.service.NoticeServiceImpl;
import kr.ac.kopo.notice.vo.NoticeVO;

/**
 * 공지 목록 (최신순)
 * 로그인하지 않아도 볼 수 있다
 */
public class NoticeListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. DB(t_notice)에서 전체 공지 조회
		NoticeService noticeService = new NoticeServiceImpl();
		List<NoticeVO> noticeList = noticeService.getNoticeList();

		// 2. 공유영역 등록
		request.setAttribute("noticeList", noticeList);

		return "/notice/list.jsp";
	}
}
