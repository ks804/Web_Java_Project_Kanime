package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.alarm.service.AlarmService;
import kr.ac.kopo.alarm.service.AlarmServiceImpl;
import kr.ac.kopo.comment.service.CommentService;
import kr.ac.kopo.comment.service.CommentServiceImpl;
import kr.ac.kopo.favorite.service.FavoriteService;
import kr.ac.kopo.favorite.service.FavoriteServiceImpl;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recommend.service.RecommendService;
import kr.ac.kopo.recommend.service.RecommendServiceImpl;
import kr.ac.kopo.util.PhotoUpload;

/**
 * 회원 탈퇴 처리 (로그인 확인은 DispatcherServlet이 먼저 한다)
 * '삭제하겠습니다'를 정확히 입력했을 때만 회원 정보와 내가 쓴 댓글·최애 애니·추천 글·받은 알림·프로필 사진을 지우고 로그아웃한다
 */
public class MemberWithdrawController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 세션에서 로그인한 회원 꺼내기
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		// 2. 관리자는 탈퇴할 수 없다 (탈퇴 화면을 거치지 않고 주소로 바로 요청할 수도 있어서 여기서 다시 확인한다)
		if("A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "관리자 계정은 탈퇴할 수 없습니다.");
			request.setAttribute("url", "/member/myInfo.do");
			return "/member/withdraw.jsp";
		}

		// 3. 파라미터 추출
		String confirmText = request.getParameter("confirmText");

		// 4. '삭제하겠습니다'를 정확히 입력했는지 확인 (틀리면 안내 문구를 담아 탈퇴 화면으로 돌아간다)
		if(confirmText == null || !confirmText.equals("삭제하겠습니다")) {
			request.setAttribute("errorMsg", "'삭제하겠습니다'를 정확히 입력해 주세요.");
			return "/member/withdrawForm.jsp";
		}

		// 5. DB 삭제 : 순서가 중요하다
		//    t_comment_like, t_comment, t_favorite, t_alarm의 member_id와 t_recommend의 writer가 t_member를 가리키고 있어서(외래키),
		//    이 회원의 기록이 남아 있으면 DB가 회원 삭제를 막는다. 그래서 기록부터 지운다
		String id = loginUser.getId();

		CommentService commentService = new CommentServiceImpl();
		commentService.removeLikeByMemberId(id);		// 5-1. 내가 다른 댓글에 누른 좋아요/싫어요
		commentService.removeCommentByMemberId(id);		// 5-2. 내가 쓴 댓글·답글 (거기에 달린 답글과 좋아요/싫어요도 같이 지워진다)

		FavoriteService favoriteService = new FavoriteServiceImpl();
		favoriteService.removeFavoriteByMemberId(id);	// 5-3. 내가 고른 최애 애니

		//    5-4. 내가 쓴 추천 글 : upload 폴더의 사진 파일을 먼저 지우고(DB에서 글을 지우면 파일 이름을 알 수 없어서) 글을 지운다
		RecommendService recommendService = new RecommendServiceImpl();
		String folder = request.getServletContext().getRealPath("/upload");
		List<String> photoList = recommendService.getPhotoListByWriter(id);
		for(int i = 0; i < photoList.size(); i++) {
			PhotoUpload.delete(folder, photoList.get(i));
		}
		recommendService.removeRecommendByWriter(id);

		AlarmService alarmService = new AlarmServiceImpl();
		alarmService.removeAlarmByMemberId(id);			// 5-5. 내가 받은 알림 (내가 쓴 답글로 다른 회원이 받은 알림은 5-2에서 답글과 같이 지워진다)

		//    5-6. 프로필 사진·배너 사진 파일 (F-27) : 회원을 지우면 파일 이름을 알 수 없어서 upload 폴더의 파일을 먼저 지운다
		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMemberById(id);
		if(member != null) {
			PhotoUpload.delete(folder, member.getProfilePhoto());
			PhotoUpload.delete(folder, member.getBannerPhoto());
		}

		memberService.removeMember(id);					// 5-7. 회원 정보 (프로필 칸도 같이 지워진다)

		// 6. 로그인 상태 해제 (세션을 통째로 없앤다)
		session.invalidate();

		// 7. 알림 후 메인으로 이동
		request.setAttribute("msg", "회원 탈퇴가 완료되었습니다. 그동안 이용해 주셔서 감사합니다.");
		request.setAttribute("url", "/");
		return "/member/withdraw.jsp";
	}
}
