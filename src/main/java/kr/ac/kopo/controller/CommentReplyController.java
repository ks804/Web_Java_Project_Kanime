package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.alarm.service.AlarmService;
import kr.ac.kopo.alarm.service.AlarmServiceImpl;
import kr.ac.kopo.alarm.vo.AlarmVO;
import kr.ac.kopo.anime.service.AnimeService;
import kr.ac.kopo.anime.service.AnimeServiceImpl;
import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.BannedWord;

/**
 * 답글 작성 처리 (애니 상세 화면에서 원댓글의 [답글]을 눌러 연 입력칸에서 post로 보낸다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 답글은 같은 애니의 원댓글에만, 한 단계만 달 수 있다 (답글에 답글 불가)
 */
public class CommentReplyController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 파라미터 추출 (원댓글 번호, 돌아갈 애니 번호, 답글 내용)
		int parentNo = toNumber(request.getParameter("parentNo"));
		int animeNo = toNumber(request.getParameter("animeNo"));
		String content = request.getParameter("content");

		// 2. 원댓글 조회 : 이미 지워졌거나 없는 번호이면 알림 후 보던 애니 상세로
		CommentService commentService = new CommentServiceImpl();
		CommentVO parent = commentService.getCommentByNo(parentNo);

		if(parent == null) {
			request.setAttribute("msg", "이미 삭제되었거나 없는 댓글입니다.");
			request.setAttribute("animeNo", animeNo);
			return "/comment/result.jsp";
		}

		// 3. 대상이 원댓글인지 확인 : 답글(parentNo가 0이 아님)에는 답글을 달 수 없다
		if(parent.getParentNo() != 0) {
			request.setAttribute("msg", "답글에는 답글을 달 수 없습니다.");
			request.setAttribute("animeNo", parent.getAnimeNo());
			return "/comment/result.jsp";
		}

		// 4. 내용 확인 (댓글 작성과 같은 규칙)
		//    줄바꿈 \r\n을 \n으로 바꿔서 500자 제한과 맞추고, 앞뒤 공백은 지운다
		if(content != null) {
			content = content.replace("\r\n", "\n").trim();
		}

		String errorMsg = null;
		if(content == null || content.equals("")) {
			errorMsg = "답글 내용을 입력해 주세요.";
		} else if(content.length() > 500) {
			errorMsg = "답글은 500자까지 쓸 수 있습니다.";
		}

		// 금지어 차단 : 내용에 금지어가 들어 있으면 막고, 걸린 단어를 알려 준다 (관리자도 같다)
		if(errorMsg == null) {
			String bannedWord = BannedWord.find(content);
			if(bannedWord != null) {
				errorMsg = "사용할 수 없는 단어가 들어 있습니다. (" + bannedWord + ")";
			}
		}

		// 문제가 있으면 안내 후 상세 화면으로 돌아간다
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/comment/writeError.jsp";
		}

		// 5. 작성 제한 확인 : 답글은 개수를 세지 않고, 10초 제한만 받는다 (관리자는 제한을 받지 않는다)
		//    댓글·답글을 쓴 뒤 10초가 지나지 않았으면 안내 후 상세 화면으로 돌아간다
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!"A".equals(loginUser.getRole())) {
			int waitSecond = commentService.getWaitSecond(loginUser.getId());
			if(waitSecond > 0) {
				request.setAttribute("errorMsg", "댓글·답글을 쓴 뒤 10초가 지나야 다시 쓸 수 있습니다. (" + waitSecond + "초 뒤에 다시 써 주세요)");
				return "/comment/writeError.jsp";
			}
		}

		// 6. 답글 만들기
		//    작성자는 세션의 로그인 회원으로 정하고,
		//    애니 번호는 화면에서 보낸 값이 아니라 원댓글의 애니 번호를 쓴다 (원댓글과 답글은 항상 같은 애니)
		CommentVO reply = new CommentVO();
		reply.setAnimeNo(parent.getAnimeNo());
		reply.setMemberId(loginUser.getId());
		reply.setContent(content);
		reply.setParentNo(parent.getNo());

		// 7. DB 저장 (저장하면서 새 답글 번호가 reply에 들어간다)
		commentService.addReply(reply);

		// 8. 답글 알림 (F-26) : 원댓글 작성자에게 알림을 남긴다
		//    내 댓글에 내가 답글을 단 경우에는 알림을 만들지 않는다
		if(!parent.getMemberId().equals(loginUser.getId())) {

			// 알림 문구에 넣을 애니 제목
			AnimeService animeService = new AnimeServiceImpl();
			AnimeVO anime = animeService.getAnimeByNo(parent.getAnimeNo());
			String animeTitle = "";
			if(anime != null) {
				animeTitle = anime.getTitle();
			}

			// 관리자가 쓴 답글은 닉네임 대신 '관리자'로 보여 준다 (댓글 작성자 표시와 같다)
			String writerName = loginUser.getNickname();
			if("A".equals(loginUser.getRole())) {
				writerName = "관리자";
			}

			AlarmVO alarm = new AlarmVO();
			alarm.setMemberId(parent.getMemberId());
			alarm.setCommentNo(reply.getNo());
			alarm.setMessage(writerName + "님이 「" + animeTitle + "」의 내 댓글에 답글을 남겼습니다.");
			alarm.setLink("/anime/detail.do?no=" + parent.getAnimeNo() + "#comment" + reply.getNo());

			AlarmService alarmService = new AlarmServiceImpl();
			alarmService.addReplyAlarm(alarm);
		}

		// 9. 알림 창(alert) 없이 그 애니의 상세 화면 1페이지로 redirect
		//    답글이 달린 묶음은 가장 최근에 글이 쓰인 묶음이 되어 1페이지 맨 위로 올라간다 (새 답글은 원댓글 아래 맨 끝)
		//    #comment원댓글번호를 붙여서 화면이 답글을 단 원댓글 위치로 내려가게 한다
		return "redirect:/anime/detail.do?no=" + parent.getAnimeNo() + "#comment" + parent.getNo();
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
