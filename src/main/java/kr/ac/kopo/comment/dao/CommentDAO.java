package kr.ac.kopo.comment.dao;

import java.util.List;

import kr.ac.kopo.comment.vo.CommentVO;

public interface CommentDAO {

	/**
	 * 회원 아이디로 그 회원이 쓴 댓글 조회 (애니 제목, 좋아요·싫어요 수 포함, 최신순)
	 */
	List<CommentVO> findByMemberId(String memberId);

	/**
	 * 댓글 저장 (애니 번호, 작성자 아이디, 내용)
	 */
	void save(CommentVO comment);

	/**
	 * 답글 저장 (원댓글의 애니 번호, 작성자 아이디, 내용, 원댓글 번호)
	 */
	void saveReply(CommentVO comment);

	/**
	 * 댓글 시퀀스에서 다음 번호 받기 (답글을 저장하기 전에 번호를 먼저 받아서 알림(F-26)에 쓴다)
	 */
	int findNextNo();

	/**
	 * 애니 번호로 그 애니의 댓글·답글 중 한 페이지 조회 (작성자 닉네임·권한, 좋아요·싫어요 수 포함)
	 * 원댓글과 거기에 달린 답글을 한 묶음으로 보고, 가장 오래된 묶음부터 10개씩 잘라 한 페이지로 만든다 (페이지 나누기)
	 * skip : 오래된 쪽에서 건너뛸 묶음 수 (Controller가 페이지 번호로 계산한다)
	 * 묶음은 최근에 글(원댓글·답글)이 쓰인 순, 답글은 원댓글 바로 아래에 오래된 순
	 */
	List<CommentVO> findByAnimeNo(int animeNo, String loginId, int skip);

	/**
	 * 이 애니의 원댓글 수 (페이지 나누기에서 전체 페이지 수를 구할 때 쓴다, 답글은 세지 않는다)
	 */
	int countParentByAnimeNo(int animeNo);

	/**
	 * 댓글 번호로 댓글 하나 조회 (애니 제목 포함, 없는 번호이면 null)
	 */
	CommentVO findByNo(int no);

	/**
	 * 댓글 내용 수정
	 */
	void update(CommentVO comment);

	/**
	 * 댓글 삭제 (달린 답글과 좋아요/싫어요는 DB의 on delete cascade로 같이 지워진다)
	 */
	void delete(int no);

	/**
	 * 이 회원이 이 댓글에 누른 기록 조회 ('L' 좋아요 / 'D' 싫어요 / 누른 적 없으면 null)
	 */
	String findLikeType(int commentNo, String memberId);

	/**
	 * 좋아요/싫어요 기록 저장 (처음 누를 때)
	 */
	void saveLike(int commentNo, String memberId, String likeType);

	/**
	 * 좋아요/싫어요 기록 변경 (좋아요 → 싫어요처럼 다른 버튼을 누를 때)
	 */
	void updateLike(int commentNo, String memberId, String likeType);

	/**
	 * 좋아요/싫어요 기록 삭제 (같은 버튼을 다시 눌러 취소할 때)
	 */
	void deleteLike(int commentNo, String memberId);

	/**
	 * 이 회원이 누른 좋아요/싫어요 기록 전부 삭제 (회원 탈퇴)
	 */
	void deleteLikeByMemberId(String memberId);

	/**
	 * 이 회원이 쓴 댓글·답글 전부 삭제 (회원 탈퇴)
	 * 그 댓글에 달린 답글과 좋아요/싫어요는 DB의 on delete cascade로 같이 지워진다
	 */
	void deleteByMemberId(String memberId);

	/**
	 * 이 회원이 이 애니에 쓴 원댓글 수 (작성 제한, 답글은 세지 않는다)
	 */
	int countByAnimeNoAndMemberId(int animeNo, String memberId);

	/**
	 * 최근 10초 안에 이 회원이 댓글·답글을 썼으면 다시 쓸 수 있을 때까지 남은 초 (작성 제한)
	 * (10초 안에 쓴 글이 없으면 0 → 지금 쓸 수 있다)
	 */
	int findWaitSecond(String memberId);

	/**
	 * 사이트 전체 댓글 수 (원댓글 + 답글, 전체 댓글 초기화 화면)
	 */
	int countAll();

	/**
	 * 사이트 전체 좋아요/싫어요 기록 수 (전체 댓글 초기화 화면)
	 */
	int countAllLike();

	/**
	 * 모든 댓글 삭제 (전체 댓글 초기화)
	 * 답글과 좋아요/싫어요는 DB의 on delete cascade로 같이 지워진다
	 */
	void deleteAll();
}
