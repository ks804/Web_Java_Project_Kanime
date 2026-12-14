package kr.ac.kopo.alarm.service;

import java.util.List;

import kr.ac.kopo.alarm.vo.AlarmVO;

public interface AlarmService {

	/**
	 * 읽지 않은 알림 수
	 */
	int getUnreadCount(String memberId);

	/**
	 * 받은 알림 목록 (최신순)
	 */
	List<AlarmVO> getAlarmList(String memberId);

	/**
	 * 알림 하나 (없는 번호이면 null)
	 */
	AlarmVO getAlarmByNo(int no);

	/**
	 * 답글 알림 만들기 (원댓글 작성자에게)
	 */
	void addReplyAlarm(AlarmVO alarm);

	/**
	 * 공지 알림 만들기 (공지를 쓴 관리자를 뺀 모든 회원에게)
	 */
	void addNoticeAlarm(int noticeNo, String message, String link, String writerId);

	/**
	 * 알림 하나를 읽음으로
	 */
	void readAlarm(int no);

	/**
	 * 알림을 모두 읽음으로
	 */
	void readAllAlarm(String memberId);

	/**
	 * 읽은 알림 모두 삭제
	 */
	void removeReadAlarm(String memberId);

	/**
	 * 받은 알림 모두 삭제 (회원 탈퇴)
	 */
	void removeAlarmByMemberId(String memberId);
}
