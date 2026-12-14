package kr.ac.kopo.anime.vo;

/**
 * 애니 하나의 정보 (t_anime 테이블의 한 줄 + 화면에 보여 줄 값)
 */
public class AnimeVO {

	private int no;
	private String title;
	private String genre;		// '판타지/SF, 액션, 드라마'처럼 쉼표로 여러 개
	private String grade;		// S+ ~ D-, 논외
	private String story;		// 줄거리
	private String poster;		// 포스터 파일명 (images 폴더에 있다)

	// 화면에 보여 주려고 같이 조회하는 값
	private int commentCnt;		// 댓글 수 (따로 저장하지 않고 t_comment에서 센다)

	public AnimeVO() {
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

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getStory() {
		return story;
	}

	public void setStory(String story) {
		this.story = story;
	}

	public String getPoster() {
		return poster;
	}

	public void setPoster(String poster) {
		this.poster = poster;
	}

	public int getCommentCnt() {
		return commentCnt;
	}

	public void setCommentCnt(int commentCnt) {
		this.commentCnt = commentCnt;
	}

	@Override
	public String toString() {
		return "AnimeVO [no=" + no + ", title=" + title + ", genre=" + genre + ", grade=" + grade + ", story=" + story
				+ ", poster=" + poster + ", commentCnt=" + commentCnt + "]";
	}
}
