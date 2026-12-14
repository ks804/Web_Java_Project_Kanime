package kr.ac.kopo.notice.service;

import java.util.List;

import kr.ac.kopo.notice.vo.NoticeVO;

public interface NoticeService {

	List<NoticeVO> getNoticeList();		// 전체 공지 목록 (최신순)

	NoticeVO getNoticeByNo(int no);		// 공지 하나 (없는 번호이면 null)

	void addNotice(NoticeVO notice);	// 새 공지 저장

	void modifyNotice(NoticeVO notice);	// 공지 수정 (수정일도 기록)

	void removeNotice(int no);			// 공지 삭제
}
