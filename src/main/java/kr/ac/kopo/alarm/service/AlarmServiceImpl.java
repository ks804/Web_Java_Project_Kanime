package kr.ac.kopo.alarm.service;

import java.util.List;

import kr.ac.kopo.alarm.dao.AlarmDAO;
import kr.ac.kopo.alarm.dao.AlarmDAOImpl;
import kr.ac.kopo.alarm.vo.AlarmVO;

public class AlarmServiceImpl implements AlarmService {

	private AlarmDAO alarmDao;

	public AlarmServiceImpl() {
		alarmDao = new AlarmDAOImpl();
	}

	@Override
	public int getUnreadCount(String memberId) {
		return alarmDao.countUnread(memberId);
	}

	@Override
	public List<AlarmVO> getAlarmList(String memberId) {
		return alarmDao.findByMemberId(memberId);
	}

	@Override
	public AlarmVO getAlarmByNo(int no) {
		return alarmDao.findByNo(no);
	}

	@Override
	public void addReplyAlarm(AlarmVO alarm) {
		alarmDao.saveReplyAlarm(alarm);
	}

	@Override
	public void addNoticeAlarm(int noticeNo, String message, String link, String writerId) {
		alarmDao.saveNoticeAlarm(noticeNo, message, link, writerId);
	}

	@Override
	public void readAlarm(int no) {
		alarmDao.updateRead(no);
	}

	@Override
	public void readAllAlarm(String memberId) {
		alarmDao.updateReadAll(memberId);
	}

	@Override
	public void removeReadAlarm(String memberId) {
		alarmDao.deleteRead(memberId);
	}

	@Override
	public void removeAlarmByMemberId(String memberId) {
		alarmDao.deleteByMemberId(memberId);
	}
}
