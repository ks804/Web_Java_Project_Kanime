package kr.ac.kopo.comment.service;

import java.util.List;

import kr.ac.kopo.comment.vo.CommentVO;

public interface CommentService {

	List<CommentVO> getCommentListByMemberId(String memberId);	// 내가 쓴 댓글 목록

	void addComment(CommentVO comment);		// 댓글 등록

	void addReply(CommentVO comment);		// 답글 등록

	List<CommentVO> getCommentListByAnimeNo(int animeNo, String loginId, int skip);	// 애니 상세의 댓글 목록 한 페이지 (묶음 10개, 최근에 글이 쓰인 순, 답글은 그 아래, 내가 누른 좋아요 포함)

	int getParentCommentCount(int animeNo);			// 이 애니의 원댓글 수 (전체 페이지 수 계산용)

	CommentVO getCommentByNo(int no);		// 댓글 하나 (없으면 null)

	void modifyComment(CommentVO comment);	// 댓글 내용 수정

	void removeComment(int no);				// 댓글 삭제 (답글·좋아요도 같이 지워진다)

	String getLikeType(int commentNo, String memberId);				// 이 회원이 누른 것 ('L', 'D', null)

	void addLike(int commentNo, String memberId, String likeType);		// 좋아요/싫어요 처음 누르기

	void modifyLike(int commentNo, String memberId, String likeType);	// 좋아요 ↔ 싫어요 바꾸기

	void removeLike(int commentNo, String memberId);					// 같은 버튼을 다시 눌러 취소

	void removeLikeByMemberId(String memberId);		// 회원 탈퇴 : 이 회원이 누른 좋아요/싫어요 전부 삭제

	void removeCommentByMemberId(String memberId);	// 회원 탈퇴 : 이 회원이 쓴 댓글·답글 전부 삭제 (달린 답글·좋아요도 같이 지워진다)

	int getCommentCount(int animeNo, String memberId);	// 작성 제한 : 이 회원이 이 애니에 쓴 원댓글 수 (답글은 세지 않는다)

	int getWaitSecond(String memberId);				// 작성 제한 : 다음 댓글·답글을 쓸 수 있을 때까지 남은 초 (지금 쓸 수 있으면 0)

	int getAllCommentCount();		// 전체 댓글 초기화 : 사이트 전체 댓글 수 (원댓글 + 답글)

	int getAllLikeCount();			// 전체 댓글 초기화 : 사이트 전체 좋아요/싫어요 기록 수

	void removeAllComment();		// 전체 댓글 초기화 : 모든 댓글 삭제 (답글·좋아요/싫어요도 같이 지워진다)
}
