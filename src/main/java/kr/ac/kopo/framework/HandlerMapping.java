package kr.ac.kopo.framework;

import java.util.HashMap;
import java.util.Map;

import kr.ac.kopo.controller.AlarmDeleteReadController;
import kr.ac.kopo.controller.AlarmListController;
import kr.ac.kopo.controller.AlarmReadAllController;
import kr.ac.kopo.controller.AlarmReadController;
import kr.ac.kopo.controller.AnimeDetailController;
import kr.ac.kopo.controller.AnimeListController;
import kr.ac.kopo.controller.AnimeUpdateController;
import kr.ac.kopo.controller.AnimeUpdateFormController;
import kr.ac.kopo.controller.AnimeWriteController;
import kr.ac.kopo.controller.AnimeWriteFormController;
import kr.ac.kopo.controller.CommentDeleteController;
import kr.ac.kopo.controller.CommentLikeController;
import kr.ac.kopo.controller.CommentReplyController;
import kr.ac.kopo.controller.CommentResetController;
import kr.ac.kopo.controller.CommentResetFormController;
import kr.ac.kopo.controller.CommentUpdateController;
import kr.ac.kopo.controller.CommentUpdateFormController;
import kr.ac.kopo.controller.CommentWriteController;
import kr.ac.kopo.controller.Controller;
import kr.ac.kopo.controller.FavoriteAddController;
import kr.ac.kopo.controller.FavoriteDeleteController;
import kr.ac.kopo.controller.FavoriteFormController;
import kr.ac.kopo.controller.MemberJoinController;
import kr.ac.kopo.controller.MemberJoinFormController;
import kr.ac.kopo.controller.MemberLoginController;
import kr.ac.kopo.controller.MemberLoginFormController;
import kr.ac.kopo.controller.MemberLogoutController;
import kr.ac.kopo.controller.MemberMyInfoController;
import kr.ac.kopo.controller.MemberNicknameController;
import kr.ac.kopo.controller.MemberNicknameFormController;
import kr.ac.kopo.controller.MemberProfileController;
import kr.ac.kopo.controller.MemberProfileEditController;
import kr.ac.kopo.controller.MemberProfileEditFormController;
import kr.ac.kopo.controller.MemberWithdrawController;
import kr.ac.kopo.controller.MemberWithdrawFormController;
import kr.ac.kopo.controller.NoticeDeleteController;
import kr.ac.kopo.controller.NoticeDetailController;
import kr.ac.kopo.controller.NoticeListController;
import kr.ac.kopo.controller.NoticeUpdateController;
import kr.ac.kopo.controller.NoticeUpdateFormController;
import kr.ac.kopo.controller.NoticeWriteController;
import kr.ac.kopo.controller.NoticeWriteFormController;
import kr.ac.kopo.controller.RecommendDeleteController;
import kr.ac.kopo.controller.RecommendDetailController;
import kr.ac.kopo.controller.RecommendListController;
import kr.ac.kopo.controller.RecommendUpdateController;
import kr.ac.kopo.controller.RecommendUpdateFormController;
import kr.ac.kopo.controller.RecommendWriteController;
import kr.ac.kopo.controller.RecommendWriteFormController;

/**
 * 요청 URI와 그 요청을 처리할 Controller를 짝지어 저장하는 클래스
 */
public class HandlerMapping {

	private Map<String, Controller> mappings;

	public HandlerMapping() {
		mappings = new HashMap<String, Controller>();

		// 기능을 하나 만들 때마다 여기에 URI와 Controller를 한 줄씩 추가한다

		// 회원
		mappings.put("/member/joinForm.do", new MemberJoinFormController());
		mappings.put("/member/join.do", new MemberJoinController());
		mappings.put("/member/loginForm.do", new MemberLoginFormController());
		mappings.put("/member/login.do", new MemberLoginController());
		mappings.put("/member/logout.do", new MemberLogoutController());
		mappings.put("/member/myInfo.do", new MemberMyInfoController());
		mappings.put("/member/nicknameForm.do", new MemberNicknameFormController());
		mappings.put("/member/nickname.do", new MemberNicknameController());
		mappings.put("/member/withdrawForm.do", new MemberWithdrawFormController());
		mappings.put("/member/withdraw.do", new MemberWithdrawController());
		mappings.put("/member/profile.do", new MemberProfileController());
		mappings.put("/member/profileEditForm.do", new MemberProfileEditFormController());
		mappings.put("/member/profileEdit.do", new MemberProfileEditController());

		// 애니
		mappings.put("/anime/list.do", new AnimeListController());
		mappings.put("/anime/detail.do", new AnimeDetailController());
		mappings.put("/anime/writeForm.do", new AnimeWriteFormController());
		mappings.put("/anime/write.do", new AnimeWriteController());
		mappings.put("/anime/updateForm.do", new AnimeUpdateFormController());
		mappings.put("/anime/update.do", new AnimeUpdateController());

		// 댓글
		mappings.put("/comment/write.do", new CommentWriteController());
		mappings.put("/comment/updateForm.do", new CommentUpdateFormController());
		mappings.put("/comment/update.do", new CommentUpdateController());
		mappings.put("/comment/delete.do", new CommentDeleteController());
		mappings.put("/comment/reply.do", new CommentReplyController());
		mappings.put("/comment/like.do", new CommentLikeController());
		mappings.put("/comment/resetForm.do", new CommentResetFormController());
		mappings.put("/comment/reset.do", new CommentResetController());

		// 공지
		mappings.put("/notice/list.do", new NoticeListController());
		mappings.put("/notice/detail.do", new NoticeDetailController());
		mappings.put("/notice/writeForm.do", new NoticeWriteFormController());
		mappings.put("/notice/write.do", new NoticeWriteController());
		mappings.put("/notice/updateForm.do", new NoticeUpdateFormController());
		mappings.put("/notice/update.do", new NoticeUpdateController());
		mappings.put("/notice/delete.do", new NoticeDeleteController());

		// 최애 애니
		mappings.put("/favorite/form.do", new FavoriteFormController());
		mappings.put("/favorite/add.do", new FavoriteAddController());
		mappings.put("/favorite/delete.do", new FavoriteDeleteController());

		// 추천 게시판
		mappings.put("/recommend/list.do", new RecommendListController());
		mappings.put("/recommend/detail.do", new RecommendDetailController());
		mappings.put("/recommend/writeForm.do", new RecommendWriteFormController());
		mappings.put("/recommend/write.do", new RecommendWriteController());
		mappings.put("/recommend/updateForm.do", new RecommendUpdateFormController());
		mappings.put("/recommend/update.do", new RecommendUpdateController());
		mappings.put("/recommend/delete.do", new RecommendDeleteController());

		// 알림
		mappings.put("/alarm/list.do", new AlarmListController());
		mappings.put("/alarm/read.do", new AlarmReadController());
		mappings.put("/alarm/readAll.do", new AlarmReadAllController());
		mappings.put("/alarm/deleteRead.do", new AlarmDeleteReadController());
	}

	public Controller getController(String uri) {
		return mappings.get(uri);
	}
}
