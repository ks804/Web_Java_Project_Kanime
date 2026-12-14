package kr.ac.kopo.notice.service;

import java.util.List;

import kr.ac.kopo.notice.dao.NoticeDAO;
import kr.ac.kopo.notice.dao.NoticeDAOImpl;
import kr.ac.kopo.notice.vo.NoticeVO;

public class NoticeServiceImpl implements NoticeService {

	private NoticeDAO noticeDao;

	public NoticeServiceImpl() {
		noticeDao = new NoticeDAOImpl();
	}

	@Override
	public List<NoticeVO> getNoticeList() {
		return noticeDao.findAll();
	}

	@Override
	public NoticeVO getNoticeByNo(int no) {
		return noticeDao.findByNo(no);
	}

	@Override
	public void addNotice(NoticeVO notice) {
		// 번호를 먼저 받아 notice에 넣고 저장한다 (Controller가 notice.getNo()로 새 공지 번호를 알 수 있다 → 공지 알림(F-26))
		int no = noticeDao.findNextNo();
		notice.setNo(no);
		noticeDao.save(notice);
	}

	@Override
	public void modifyNotice(NoticeVO notice) {
		noticeDao.update(notice);
	}

	@Override
	public void removeNotice(int no) {
		noticeDao.delete(no);
	}
}
