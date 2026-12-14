package kr.ac.kopo.notice.dao;

import java.util.List;

import kr.ac.kopo.notice.vo.NoticeVO;

public interface NoticeDAO {

	/**
	 * 전체 공지 조회 (최신순)
	 */
	List<NoticeVO> findAll();

	/**
	 * 공지 번호로 공지 하나 조회 (없는 번호이면 null)
	 */
	NoticeVO findByNo(int no);

	/**
	 * 새 공지 저장 (제목, 내용, 작성자)
	 */
	void save(NoticeVO notice);

	/**
	 * 공지 시퀀스에서 다음 번호 받기 (공지를 저장하기 전에 번호를 먼저 받아서 알림(F-26)에 쓴다)
	 */
	int findNextNo();

	/**
	 * 공지 수정 (제목, 내용을 바꾸고 수정일을 지금 시간으로)
	 */
	void update(NoticeVO notice);

	/**
	 * 공지 삭제
	 */
	void delete(int no);
}
