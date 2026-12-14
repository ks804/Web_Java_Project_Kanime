package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.BannedWord;

/**
 * 댓글 수정 처리 (수정 화면에서 post로 보낸다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 작성자 본인만 수정할 수 있다 (관리자도 남의 댓글은 수정할 수 없다)
 */
public class CommentUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 파라미터 추출 (댓글 번호, 돌아갈 애니 번호, 새 내용, 보던 페이지)
		//    page가 없으면 0이 되고, 상세 화면에서 1페이지로 바뀐다
		int no = toNumber(request.getParameter("no"));
		int animeNo = toNumber(request.getParameter("animeNo"));
		String content = request.getParameter("content");
		int page = toNumber(request.getParameter("page"));

		// 2. 댓글 조회 : 이미 지워졌거나 없는 번호이면 알림 후 보던 애니 상세로
		CommentService commentService = new CommentServiceImpl();
		CommentVO comment = commentService.getCommentByNo(no);

		if(comment == null) {
			request.setAttribute("msg", "이미 삭제되었거나 없는 댓글입니다.");
			request.setAttribute("animeNo", animeNo);
			return "/comment/result.jsp";
		}

		// 3. 권한 확인 : 작성자 본인만 (수정 화면을 거치지 않고 바로 보낸 요청도 여기서 막는다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!comment.getMemberId().equals(loginUser.getId())) {
			request.setAttribute("msg", "권한이 없습니다.");
			request.setAttribute("animeNo", comment.getAnimeNo());
			return "/comment/result.jsp";
		}

		// 4. 내용 확인 (댓글 작성과 같은 규칙)
		//    줄바꿈 \r\n을 \n으로 바꿔서 500자 제한과 맞추고, 앞뒤 공백은 지운다
		if(content != null) {
			content = content.replace("\r\n", "\n").trim();
		}

		String errorMsg = null;
		if(content == null || content.equals("")) {
			errorMsg = "댓글 내용을 입력해 주세요.";
		} else if(content.length() > 500) {
			errorMsg = "댓글은 500자까지 쓸 수 있습니다.";
		}

		// 금지어 차단 : 고친 내용에 금지어가 들어 있으면 막고, 걸린 단어를 알려 준다 (관리자도 같다)
		if(errorMsg == null) {
			String bannedWord = BannedWord.find(content);
			if(bannedWord != null) {
				errorMsg = "사용할 수 없는 단어가 들어 있습니다. (" + bannedWord + ")";
			}
		}

		// 문제가 있으면 안내 후 수정 화면으로 돌아간다 (뒤로 가기라서 고치던 내용이 남는다)
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/comment/writeError.jsp";
		}

		// 5. DB 수정
		comment.setContent(content);
		commentService.modifyComment(comment);

		// 6. 알림 없이 그 애니의 상세 화면(보던 페이지)으로 redirect
		//    #comment번호를 붙여서 화면이 고친 댓글 위치로 내려가게 한다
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
