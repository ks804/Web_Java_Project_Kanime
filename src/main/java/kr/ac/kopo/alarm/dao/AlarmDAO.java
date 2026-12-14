package kr.ac.kopo.alarm.dao;

import java.util.List;

import kr.ac.kopo.alarm.vo.AlarmVO;

public interface AlarmDAO {

	/**
	 * 회원의 읽지 않은 알림 수 (상단 메뉴의 '알림 3')
	 */
	int countUnread(String memberId);

	/**
	 * 회원이 받은 알림 전체 (최신순)
	 */
	List<AlarmVO> findByMemberId(String memberId);

	/**
	 * 알림 번호로 알림 하나 조회 (없는 번호이면 null)
	 */
	AlarmVO findByNo(int no);

	/**
	 * 답글 알림 저장 (받는 회원, 새 답글 번호, 문구, 주소) : 원댓글 작성자 한 명에게
	 */
	void saveReplyAlarm(AlarmVO alarm);

	/**
	 * 공지 알림 저장 (새 공지 번호, 문구, 주소) : 공지를 쓴 관리자를 뺀 모든 회원에게 한 줄씩
	 */
	void saveNoticeAlarm(int noticeNo, String message, String link, String writerId);

	/**
	 * 알림 하나를 읽음으로 바꾼다
	 */
	void updateRead(int no);

	/**
	 * 회원의 알림을 모두 읽음으로 바꾼다
	 */
	void updateReadAll(String memberId);

	/**
	 * 회원의 읽은 알림을 모두 삭제
	 */
	void deleteRead(String memberId);

	/**
	 * 회원이 받은 알림을 모두 삭제 (회원 탈퇴 때 쓴다)
	 */
	void deleteByMemberId(String memberId);
}
