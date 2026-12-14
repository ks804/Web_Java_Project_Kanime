package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 전체 댓글 초기화 화면 (관리자가 내 정보 맨 아래의 '전체 댓글 초기화'를 누르면 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class CommentResetFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 관리자인지 확인 (링크를 숨긴 것과 별개로 서버에서 다시 확인)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			request.setAttribute("url", "/member/myInfo.do");
			return "/comment/reset.jsp";
		}

		// 2. 지워질 개수를 미리 보여 주려고 지금 댓글 수와 좋아요/싫어요 수를 센다
		CommentService commentService = new CommentServiceImpl();
		int commentCount = commentService.getAllCommentCount();
		int likeCount = commentService.getAllLikeCount();

		// 3. 공유영역 등록
		request.setAttribute("commentCount", commentCount);
		request.setAttribute("likeCount", likeCount);

		return "/comment/resetForm.jsp";
	}
}
