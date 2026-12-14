package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.favorite.service.FavoriteService;
import kr.ac.kopo.favorite.service.FavoriteServiceImpl;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 간이 프로필 보기 (F-27)
 * 댓글·답글, 추천 게시판의 작성자 이름을 누르면 온다 (/member/profile.do?nickname=닉네임)
 * 배너, 프로필 사진, 닉네임, 최애 애니를 보여 준다
 * 로그인하지 않아도 볼 수 있다
 * 주소에는 아이디 대신 닉네임을 넣는다 (로그인 아이디가 다른 사람에게 보이지 않게)
 */
public class MemberProfileController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 파라미터 추출 (닉네임)
		String nickname = request.getParameter("nickname");

		// 2. 닉네임으로 회원 조회
		MemberService memberService = new MemberServiceImpl();
		MemberVO member = null;
		if(nickname != null) {
			member = memberService.getMemberByNickname(nickname);
		}

		// 3. 없는 회원이거나 관리자이면 알림 후 전 화면으로 돌아간다
		//    관리자는 어디서나 닉네임 대신 '관리자'로 보이므로, 주소에 닉네임을 직접 넣어도 프로필을 보여 주지 않는다
		if(member == null || "A".equals(member.getRole())) {
			request.setAttribute("errorMsg", "해당 회원을 찾을 수 없습니다.");
			return "/member/profileError.jsp";
		}

		// 4. 그 회원의 최애 애니 조회 (고른 순서대로, 최대 5개)
		FavoriteService favoriteService = new FavoriteServiceImpl();
		List<AnimeVO> favoriteList = favoriteService.getFavoriteList(member.getId());

		// 5. 공유영역 등록 (아이디는 화면에 보여 주지 않는다)
		request.setAttribute("member", member);
		request.setAttribute("favoriteList", favoriteList);

		return "/member/profile.jsp";
	}
}
