package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 댓글 좋아요/싫어요 처리 (like.do?no=5&type=L&animeNo=1, 상세 화면의 버튼을 누르면 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 한 회원은 한 댓글에 좋아요와 싫어요 중 하나만 남길 수 있다
 *   - 누른 기록이 없으면      → 저장
 *   - 같은 버튼을 다시 누르면 → 취소(기록 삭제)
 *   - 다른 버튼을 누르면      → 바꾸기
 */
public class CommentLikeController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 파라미터 추출 (댓글 번호, 누른 버튼 'L' 좋아요 / 'D' 싫어요, 돌아갈 애니 번호, 보던 페이지)
		//    page가 없으면 0이 되고, 상세 화면에서 1페이지로 바뀐다
		int no = toNumber(request.getParameter("no"));
		int animeNo = toNumber(request.getParameter("animeNo"));
		String type = request.getParameter("type");
		int page = toNumber(request.getParameter("page"));

		// 2. 버튼 값 확인 : 'L', 'D'가 아니면 잘못된 요청 (주소를 직접 고친 경우)
		if(!"L".equals(type) && !"D".equals(type)) {
			request.setAttribute("msg", "잘못된 요청입니다.");
			request.setAttribute("animeNo", animeNo);
			return "/comment/result.jsp";
		}

		// 3. 댓글 조회 : 이미 지워졌거나 없는 번호이면 알림 후 보던 애니 상세로
		CommentService commentService = new CommentServiceImpl();
		CommentVO comment = commentService.getCommentByNo(no);

		if(comment == null) {
			request.setAttribute("msg", "이미 삭제되었거나 없는 댓글입니다.");
			request.setAttribute("animeNo", animeNo);
			return "/comment/result.jsp";
		}

		// 4. 이 회원이 이 댓글에 누른 기록 확인 ('L', 'D', 누른 적 없으면 null)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		String myType = commentService.getLikeType(no, loginUser.getId());

		// 5. 기록이 없으면 저장, 같은 버튼이면 취소, 다른 버튼이면 바꾸기
		if(myType == null) {
			commentService.addLike(no, loginUser.getId(), type);
		} else if(myType.equals(type)) {
			commentService.removeLike(no, loginUser.getId());
		} else {
			commentService.modifyLike(no, loginUser.getId(), type);
		}

		// 6. 알림 없이 그 애니의 상세 화면(보던 페이지)으로 redirect
		//    주소 끝에 #comment번호를 붙여서 화면이 누른 댓글 위치로 내려가게 한다
		return "redirect:/anime/detail.do?no=" + comment.getAnimeNo() + "&page=" + page + "#comment" + no;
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
