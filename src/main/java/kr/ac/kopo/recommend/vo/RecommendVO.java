package kr.ac.kopo.recommend.vo;

/**
 * 추천 글 하나의 정보 (t_recommend 테이블의 한 줄 + 작성자 닉네임·권한)
 */
public class RecommendVO {

	private int no;
	private String title;
	private String content;
	private String photo;		// 사진 파일 이름 (사진이 없으면 null)
	private String writer;		// 작성한 회원 아이디
	private String nickname;	// 작성자 닉네임 (t_member에서 같이 조회)
	private String role;		// 작성자 권한 ('A'이면 화면에 닉네임 대신 '관리자')
	private String regDate;		// 작성일
	private String modDate;		// 수정일 (수정한 적이 없으면 null → 있으면 화면에 '· 수정됨' 표시)

	public RecommendVO() {
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public String getWriter() {
		return writer;
	}

	public void setWriter(String writer) {
		this.writer = writer;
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

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public String getModDate() {
		return modDate;
	}

	public void setModDate(String modDate) {
		this.modDate = modDate;
	}

	@Override
	public String toString() {
		return "RecommendVO [no=" + no + ", title=" + title + ", content=" + content + ", photo=" + photo
				+ ", writer=" + writer + ", nickname=" + nickname + ", role=" + role + ", regDate=" + regDate
				+ ", modDate=" + modDate + "]";
	}
}
