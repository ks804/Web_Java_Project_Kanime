package kr.ac.kopo.alarm.vo;

/**
 * 알림 하나의 정보 (t_alarm 테이블의 한 줄)
 */
public class AlarmVO {

	private int no;
	private String memberId;	// 알림을 받는 회원 아이디
	private String alarmType;	// 'R' 내 댓글에 달린 답글, 'N' 새 공지
	private int commentNo;		// 답글 알림이면 새 답글 번호 (공지 알림이면 0)
	private int noticeNo;		// 공지 알림이면 새 공지 번호 (답글 알림이면 0)
	private String message;		// 화면에 보여 줄 알림 문구
	private String link;		// 알림을 누르면 갈 주소 (컨텍스트 경로 뒤의 주소, 예: /notice/detail.do?no=2)
	private String readYn;		// 'N' 읽지 않음, 'Y' 읽음
	private String regDate;		// 알림이 생긴 날짜

	public AlarmVO() {
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getAlarmType() {
		return alarmType;
	}

	public void setAlarmType(String alarmType) {
		this.alarmType = alarmType;
	}

	public int getCommentNo() {
		return commentNo;
	}

	public void setCommentNo(int commentNo) {
		this.commentNo = commentNo;
	}

	public int getNoticeNo() {
		return noticeNo;
	}

	public void setNoticeNo(int noticeNo) {
		this.noticeNo = noticeNo;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public String getReadYn() {
		return readYn;
	}

	public void setReadYn(String readYn) {
		this.readYn = readYn;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	@Override
	public String toString() {
		return "AlarmVO [no=" + no + ", memberId=" + memberId + ", alarmType=" + alarmType + ", commentNo="
				+ commentNo + ", noticeNo=" + noticeNo + ", message=" + message + ", link=" + link + ", readYn="
				+ readYn + ", regDate=" + regDate + "]";
	}
}
