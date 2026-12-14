package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 댓글 삭제 처리 (delete.do?no=5&animeNo=1, 상세 화면에서 확인 창의 [확인]을 누르면 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 작성자 본인이거나 관리자만 삭제할 수 있다
 * 원댓글을 지우면 달린 답글과 좋아요/싫어요도 같이 지워진다
 */
public class CommentDeleteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 파라미터 추출 (댓글 번호, 돌아갈 애니 번호, 보던 페이지)
		//    page가 없으면 0이 되고, 상세 화면에서 1페이지로 바뀐다
		int no = toNumber(request.getParameter("no"));
		int animeNo = toNumber(request.getParameter("animeNo"));
		int page = toNumber(request.getParameter("page"));

		// 2. 댓글 조회 : 이미 지워졌거나 없는 번호이면 알림 후 보던 애니 상세로
		CommentService commentService = new CommentServiceImpl();
		CommentVO comment = commentService.getCommentByNo(no);

		if(comment == null) {
			request.setAttribute("msg", "이미 삭제되었거나 없는 댓글입니다.");
			request.setAttribute("animeNo", animeNo);
			return "/comment/result.jsp";
		}

		// 3. 권한 확인 : 작성자 본인이거나 관리자(role 'A')여야 한다
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		boolean isWriter = comment.getMemberId().equals(loginUser.getId());
		boolean isAdmin  = "A".equals(loginUser.getRole());

		if(!isWriter && !isAdmin) {
			request.setAttribute("msg", "권한이 없습니다.");
			request.setAttribute("animeNo", comment.getAnimeNo());
			return "/comment/result.jsp";
		}

		// 4. DB 삭제
		commentService.removeComment(no);

		// 5. 알림 없이 그 애니의 상세 화면(보던 페이지)으로 redirect
		//    #comments를 붙여서 화면이 댓글 자리로 내려가게 한다
		//    (지워서 그 페이지가 없어졌으면 상세 화면에서 마지막 페이지로 바뀐다)
		return "redirect:/anime/detail.do?no=" + comment.getAnimeNo() + "&page=" + page + "#comments";
	}

	// 숫자가 아니거나 없으면 0 (0번 댓글·0번 애니는 없다)
	private int toNumber(String value) {
		try {
			return Integer.parseInt(value);
		} catch(NumberFormatException e) {
			return 0;
		}
	}
}
