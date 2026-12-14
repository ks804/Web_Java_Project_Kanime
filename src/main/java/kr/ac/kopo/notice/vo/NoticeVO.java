package kr.ac.kopo.notice.vo;

/**
 * 공지 하나의 정보 (t_notice 테이블의 한 줄)
 */
public class NoticeVO {

	private int no;
	private String title;
	private String content;
	private String writer;		// 작성한 관리자 아이디
	private String regDate;		// 작성일
	private String modDate;		// 수정일 (수정한 적이 없으면 null → 있으면 화면에 '· 수정됨' 표시)

	public NoticeVO() {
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

	public String getWriter() {
		return writer;
	}

	public void setWriter(String writer) {
		this.writer = writer;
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
		return "NoticeVO [no=" + no + ", title=" + title + ", content=" + content + ", writer=" + writer + ", regDate="
				+ regDate + ", modDate=" + modDate + "]";
	}
}
