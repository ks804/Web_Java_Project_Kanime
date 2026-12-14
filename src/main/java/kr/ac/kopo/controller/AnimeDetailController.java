package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.anime.service.AnimeService;
import kr.ac.kopo.anime.service.AnimeServiceImpl;
import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 애니 상세 (detail.do?no=3) + 그 애니의 댓글 목록
 * 로그인하지 않아도 볼 수 있다
 * 없는 애니 번호이거나 번호가 숫자가 아니면 알림 후 애니 목록으로 보낸다
 */
public class AnimeDetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 요청 URL에서 애니 번호 추출
		//    번호가 없거나 숫자가 아니면 parseInt에서 NumberFormatException이 나므로 0으로 둔다
		//    (0번 애니는 없으므로 아래 3번에서 '찾을 수 없음'으로 처리된다)
		int no = 0;
		try {
			no = Integer.parseInt(request.getParameter("no"));
		} catch(NumberFormatException e) {
			no = 0;
		}

		// 2. DB(t_anime)에서 애니 조회
		AnimeService animeService = new AnimeServiceImpl();
		AnimeVO anime = animeService.getAnimeByNo(no);

		// 3. 없는 애니이면 '찾을 수 없습니다' 알림 후 목록으로 가는 화면
		if(anime == null) {
			return "/anime/notFound.jsp";
		}

		// 4. 댓글 페이지 정하기 (페이지 나누기 : 원댓글 10개씩, 답글은 원댓글과 같은 페이지에 붙는다)
		//    원댓글과 거기에 달린 답글을 '묶음'이라고 부른다 (원댓글 수 = 묶음 수)
		//    4-1. 전체 페이지 수 : 원댓글 수를 10으로 나누고, 남는 댓글이 있으면 한 페이지 더 (댓글이 없어도 1페이지)
		//         예) 원댓글 23개 → 23 / 10 = 2, 남는 3개가 있어서 3페이지
		CommentService commentService = new CommentServiceImpl();
		int parentCount = commentService.getParentCommentCount(no);

		int totalPage = parentCount / 10;
		if(parentCount % 10 != 0) {
			totalPage++;
		}
		if(totalPage == 0) {
			totalPage = 1;
		}

		//    4-2. 보여 줄 페이지 : 주소의 page 값 (detail.do?no=3&page=2)
		//         없거나 숫자가 아니면 1페이지, 1보다 작으면 1페이지, 전체 페이지보다 크면 마지막 페이지
		//         (마지막 페이지의 댓글을 지워서 페이지가 줄어든 경우에도 마지막 페이지가 나온다)
		int currentPage = 1;
		try {
			currentPage = Integer.parseInt(request.getParameter("page"));
		} catch(NumberFormatException e) {
			currentPage = 1;
		}

		if(currentPage < 1) {
			currentPage = 1;
		}
		if(currentPage > totalPage) {
			currentPage = totalPage;
		}

		//    4-3. 건너뛸 묶음 수 : 페이지는 가장 오래된 묶음부터 10개씩 잘라서 만들고, 남는 최신 묶음이 1페이지가 된다
		//         그래서 마지막 페이지가 가장 오래된 10개이고, 1페이지 쪽으로 갈수록 최신이다
		//         예) 묶음 23개(3페이지) : 3페이지 → 0개, 2페이지 → 10개, 1페이지 → 20개를 건너뛴다 (1페이지에는 3개)
		int skip = (totalPage - currentPage) * 10;

		// 5. 이 애니의 댓글 중 그 페이지 조회
		//    (최근에 댓글·답글이 쓰인 묶음부터, 답글은 원댓글 아래에 오래된 순 → 답글이 달린 묶음은 1페이지 맨 위로 올라간다)
		//    로그인했으면 내가 누른 좋아요/싫어요도 같이 조회한다 (로그인하지 않았으면 아이디 대신 null)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		String loginId = null;
		if(loginUser != null) {
			loginId = loginUser.getId();
		}

		List<CommentVO> commentList = commentService.getCommentListByAnimeNo(no, loginId, skip);

		// 6. 작성 제한 : 일반 회원이면 이 애니에 쓴 내 원댓글 수를 센다 (화면에 '내 댓글 1 / 3'으로 보여 준다)
		//    로그인하지 않았거나 관리자(제한 없음)이면 세지 않는다 → 화면에서 myCommentCount가 비어 있다
		if(loginUser != null && !"A".equals(loginUser.getRole())) {
			int myCommentCount = commentService.getCommentCount(no, loginId);
			request.setAttribute("myCommentCount", myCommentCount);
		}

		// 7. 공유영역에 조회된 애니와 댓글 목록, 페이지 정보 등록
		request.setAttribute("anime", anime);
		request.setAttribute("commentList", commentList);
		request.setAttribute("currentPage", currentPage);	// 지금 페이지 (좋아요·수정·삭제 뒤 이 페이지로 돌아온다)
		request.setAttribute("totalPage", totalPage);		// 전체 페이지 수 (페이지 번호를 1부터 여기까지 보여 준다)

		return "/anime/detail.jsp";
	}
}
