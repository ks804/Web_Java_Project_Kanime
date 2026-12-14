package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 댓글 수정 화면 (updateForm.do?no=5&animeNo=1)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 작성자 본인만 수정할 수 있다 (관리자도 남의 댓글은 수정할 수 없다)
 */
public class CommentUpdateFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 파라미터 추출 (댓글 번호, 돌아갈 애니 번호)
		int no = toNumber(request.getParameter("no"));
		int animeNo = toNumber(request.getParameter("animeNo"));

		// 2. 댓글 조회 : 이미 지워졌거나 없는 번호이면 알림 후 보던 애니 상세로
		CommentService commentService = new CommentServiceImpl();
		CommentVO comment = commentService.getCommentByNo(no);

		if(comment == null) {
			request.setAttribute("msg", "이미 삭제되었거나 없는 댓글입니다.");
			request.setAttribute("animeNo", animeNo);
			return "/comment/result.jsp";
		}

		// 3. 권한 확인 : 댓글 작성자와 로그인한 회원이 같아야 한다 (버튼을 숨긴 것과 별개로 서버에서 다시 확인)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!comment.getMemberId().equals(loginUser.getId())) {
			request.setAttribute("msg", "권한이 없습니다.");
			request.setAttribute("animeNo", comment.getAnimeNo());
			return "/comment/result.jsp";
		}

		// 4. 수정 화면에 기존 내용을 채우려고 공유영역에 등록
		//    보던 페이지도 넘겨서, 저장하거나 취소하면 그 페이지로 돌아가게 한다 (없으면 0 → 상세 화면에서 1페이지)
		request.setAttribute("comment", comment);
		request.setAttribute("currentPage", toNumber(request.getParameter("page")));

		return "/comment/updateForm.jsp";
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
