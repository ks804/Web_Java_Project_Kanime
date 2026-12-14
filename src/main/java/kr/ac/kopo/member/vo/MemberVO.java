package kr.ac.kopo.member.vo;

/**
 * 회원 한 명의 정보 (t_member 테이블의 한 줄)
 */
public class MemberVO {

	private String id;
	private String password;
	private String nickname;
	private String role;		// 'U' 일반 회원, 'A' 관리자
	private String regDate;
	private String profilePhoto;	// 프로필 사진 파일 이름 (없으면 null) (F-27)
	private String bannerPhoto;		// 배너 사진 파일 이름 (없으면 null) (F-27)
	private String bannerColor;		// 배너 색 (red, orange … BannerColor 목록 중 하나) (F-27)

	public MemberVO() {
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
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

	public String getProfilePhoto() {
		return profilePhoto;
	}

	public void setProfilePhoto(String profilePhoto) {
		this.profilePhoto = profilePhoto;
	}

	public String getBannerPhoto() {
		return bannerPhoto;
	}

	public void setBannerPhoto(String bannerPhoto) {
		this.bannerPhoto = bannerPhoto;
	}

	public String getBannerColor() {
		return bannerColor;
	}

	public void setBannerColor(String bannerColor) {
		this.bannerColor = bannerColor;
	}

	// 비밀번호는 콘솔에 찍히지 않도록 toString()에서 뺐다
	@Override
	public String toString() {
		return "MemberVO [id=" + id + ", nickname=" + nickname + ", role=" + role + ", regDate=" + regDate
				+ ", profilePhoto=" + profilePhoto + ", bannerPhoto=" + bannerPhoto + ", bannerColor=" + bannerColor + "]";
	}
}
