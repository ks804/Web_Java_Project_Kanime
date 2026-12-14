package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.favorite.service.FavoriteService;
import kr.ac.kopo.favorite.service.FavoriteServiceImpl;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 내 정보 보기
 * 로그인한 회원의 정보, 최애 애니, 내가 쓴 댓글을 조회한다 (로그인 확인은 DispatcherServlet이 먼저 한다)
 */
public class MemberMyInfoController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. 아이디로 회원 정보 조회 (아이디, 닉네임, 가입일 / 비밀번호는 조회하지 않는다)
		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMemberById(loginUser.getId());

		// 3. 내가 쓴 댓글 조회 (애니 제목, 좋아요·싫어요 수 포함, 최신순)
		CommentService commentService = new CommentServiceImpl();
		List<CommentVO> commentList = commentService.getCommentListByMemberId(loginUser.getId());

		// 4. 내 최애 애니 조회 (고른 순서대로, 최대 5개)
		FavoriteService favoriteService = new FavoriteServiceImpl();
		List<AnimeVO> favoriteList = favoriteService.getFavoriteList(loginUser.getId());

		// 5. 공유영역 등록
		request.setAttribute("member", member);
		request.setAttribute("commentList", commentList);
		request.setAttribute("favoriteList", favoriteList);
		request.setAttribute("favoriteCount", favoriteList.size());

		return "/member/myInfo.jsp";
	}
}
