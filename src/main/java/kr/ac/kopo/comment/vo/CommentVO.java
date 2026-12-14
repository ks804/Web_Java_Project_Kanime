package kr.ac.kopo.comment.vo;

/**
 * 댓글 하나의 정보 (t_comment 테이블의 한 줄 + 화면에 보여 줄 값)
 */
public class CommentVO {

	private int no;
	private int animeNo;
	private String memberId;
	private String content;
	private int parentNo;		// 답글이면 원댓글 번호, 원댓글이면 0
	private String regDate;

	// 아래는 화면에 보여 주려고 다른 테이블에서 같이 조회하는 값
	private String nickname;	// 작성자 닉네임 (t_member)
	private String role;		// 작성자 권한 'U' 일반 회원 / 'A' 관리자 (t_member)
	private String animeTitle;	// 애니 제목 (t_anime)
	private int likeCnt;		// 좋아요 수 (t_comment_like에서 센다)
	private int dislikeCnt;		// 싫어요 수 (t_comment_like에서 센다)
	private String myLike;		// 로그인한 회원이 이 댓글에 누른 것 'L' 좋아요 / 'D' 싫어요 / null 안 누름

	public CommentVO() {
	}

	public String getMyLike() {
		return myLike;
	}

	public void setMyLike(String myLike) {
		this.myLike = myLike;
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public int getAnimeNo() {
		return animeNo;
	}

	public void setAnimeNo(int animeNo) {
		this.animeNo = animeNo;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public int getParentNo() {
		return parentNo;
	}

	public void setParentNo(int parentNo) {
		this.parentNo = parentNo;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public String getNickname() {
		return nickname;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getAnimeTitle() {
		return animeTitle;
	}

	public void setAnimeTitle(String animeTitle) {
		this.animeTitle = animeTitle;
	}

	public int getLikeCnt() {
		return likeCnt;
	}

	public void setLikeCnt(int likeCnt) {
		this.likeCnt = likeCnt;
	}

	public int getDislikeCnt() {
		return dislikeCnt;
	}

	public void setDislikeCnt(int dislikeCnt) {
		this.dislikeCnt = dislikeCnt;
	}

	@Override
	public String toString() {
		return "CommentVO [no=" + no + ", animeNo=" + animeNo + ", memberId=" + memberId + ", content=" + content
				+ ", parentNo=" + parentNo + ", regDate=" + regDate + ", nickname=" + nickname + ", role=" + role
				+ ", animeTitle=" + animeTitle + ", likeCnt="
				+ likeCnt + ", dislikeCnt=" + dislikeCnt + "]";
	}
}
