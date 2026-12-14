package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.anime.service.AnimeService;
import kr.ac.kopo.anime.service.AnimeServiceImpl;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.BannedWord;

/**
 * 댓글 작성 처리 (애니 상세 화면의 입력칸에서 post로 보낸다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 작성자는 입력받지 않고 로그인한 회원으로 정한다
 */
public class CommentWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 파라미터 추출 (애니 번호, 댓글 내용)
		//    애니 번호가 없거나 숫자가 아니면 0으로 둔다 (0번 애니는 없다)
		int animeNo = 0;
		try {
			animeNo = Integer.parseInt(request.getParameter("animeNo"));
		} catch(NumberFormatException e) {
			animeNo = 0;
		}

		String content = request.getParameter("content");

		// 2. 댓글을 달 애니가 있는지 확인 (없으면 '찾을 수 없습니다' 알림 후 목록으로)
		AnimeService animeService = new AnimeServiceImpl();
		if(animeService.getAnimeByNo(animeNo) == null) {
			return "/anime/notFound.jsp";
		}

		// 3. 내용 확인
		//    브라우저는 줄바꿈을 \r\n(2글자)으로 보내므로 \n(1글자)으로 바꿔서 입력칸의 500자 제한과 맞추고,
		//    앞뒤 공백은 지운다 (공백만 입력했으면 빈 내용이 된다)
		if(content != null) {
			content = content.replace("\r\n", "\n").trim();
		}

		String errorMsg = null;
		if(content == null || content.equals("")) {
			errorMsg = "댓글 내용을 입력해 주세요.";
		} else if(content.length() > 500) {
			errorMsg = "댓글은 500자까지 쓸 수 있습니다.";
		}

		// 금지어 차단 : 내용에 금지어가 들어 있으면 막고, 걸린 단어를 알려 준다 (관리자도 같다)
		if(errorMsg == null) {
			String bannedWord = BannedWord.find(content);
			if(bannedWord != null) {
				errorMsg = "사용할 수 없는 단어가 들어 있습니다. (" + bannedWord + ")";
			}
		}

		// 문제가 있으면 안내 후 상세 화면으로 돌아간다 (뒤로 가기라서 입력했던 내용이 남는다)
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/comment/writeError.jsp";
		}

		// 4. 작성자는 세션에 저장된 로그인 회원의 아이디로 정한다
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		CommentService commentService = new CommentServiceImpl();

		// 5. 작성 제한 확인 (관리자는 제한을 받지 않는다)
		//    5-1. 한 애니에 원댓글은 3개까지 쓸 수 있다 (내 댓글을 지우면 그만큼 다시 쓸 수 있다)
		//    5-2. 댓글·답글을 쓴 뒤 10초가 지나야 다음 글을 쓸 수 있다 (애니 상관없이)
		//    걸리면 안내 후 상세 화면으로 돌아간다 (뒤로 가기라서 입력했던 내용이 남는다)
		if(!"A".equals(loginUser.getRole())) {

			if(commentService.getCommentCount(animeNo, loginUser.getId()) >= 3) {
				request.setAttribute("errorMsg", "한 애니에는 댓글을 3개까지 쓸 수 있습니다.");
				return "/comment/writeError.jsp";
			}

			int waitSecond = commentService.getWaitSecond(loginUser.getId());
			if(waitSecond > 0) {
				request.setAttribute("errorMsg", "댓글·답글을 쓴 뒤 10초가 지나야 다시 쓸 수 있습니다. (" + waitSecond + "초 뒤에 다시 써 주세요)");
				return "/comment/writeError.jsp";
			}
		}

		CommentVO comment = new CommentVO();
		comment.setAnimeNo(animeNo);
		comment.setMemberId(loginUser.getId());
		comment.setContent(content);

		// 6. DB 저장
		commentService.addComment(comment);

		// 7. 알림 없이 그 애니의 상세 화면으로 redirect
		//    (redirect라서 상세 화면에서 새로 고침을 눌러도 등록이 다시 되지 않는다)
		return "redirect:/anime/detail.do?no=" + animeNo;
	}
}
