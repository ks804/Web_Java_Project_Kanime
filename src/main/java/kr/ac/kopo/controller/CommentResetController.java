package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 전체 댓글 초기화 처리 (초기화 화면에서 확인 창을 확인하면 post로 보낸다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 관리자(role 'A')만 쓸 수 있다
 */
public class CommentResetController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 관리자인지 확인 (초기화 화면을 거치지 않고 바로 보낸 요청도 여기서 막는다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			request.setAttribute("url", "/member/myInfo.do");
			return "/comment/reset.jsp";
		}

		// 2. 지울 댓글 수를 먼저 센다 (알림에 몇 개를 지웠는지 보여 주려고)
		CommentService commentService = new CommentServiceImpl();
		int commentCount = commentService.getAllCommentCount();

		// 지울 댓글이 없으면 지우지 않고 내 정보로 돌아간다
		if(commentCount == 0) {
			request.setAttribute("msg", "삭제할 댓글이 없습니다.");
			request.setAttribute("url", "/member/myInfo.do");
			return "/comment/reset.jsp";
		}

		// 3. 모든 댓글 삭제 (답글과 좋아요/싫어요도 DB에서 같이 지워진다)
		commentService.removeAllComment();

		// 4. 알림 후 애니 목록(메인)으로 (제목 옆 댓글 수가 모두 (0)이 된다)
		request.setAttribute("msg", "댓글 " + commentCount + "개를 모두 삭제했습니다.");
		request.setAttribute("url", "/anime/list.do");
		return "/comment/reset.jsp";
	}
}
