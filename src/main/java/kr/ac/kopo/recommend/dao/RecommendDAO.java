package kr.ac.kopo.recommend.dao;

import java.util.List;

import kr.ac.kopo.recommend.vo.RecommendVO;

public interface RecommendDAO {

	/**
	 * 전체 추천 글 수 (페이지 수를 정할 때 쓴다)
	 */
	int countAll();

	/**
	 * 추천 글 목록 한 페이지 조회 (최신 글부터, skip개를 건너뛰고 10개)
	 */
	List<RecommendVO> findPage(int skip);

	/**
	 * 글 번호로 추천 글 하나 조회 (작성자 닉네임·권한 포함, 없는 번호이면 null)
	 */
	RecommendVO findByNo(int no);

	/**
	 * 새 추천 글 저장 (제목, 내용, 사진 파일 이름, 작성자)
	 */
	void save(RecommendVO recommend);

	/**
	 * 추천 글 수정 (제목, 내용, 사진 파일 이름을 바꾸고 수정일을 지금 시간으로)
	 */
	void update(RecommendVO recommend);

	/**
	 * 추천 글 삭제
	 */
	void delete(int no);

	/**
	 * 회원이 쓴 추천 글의 사진 파일 이름 목록 (회원 탈퇴 때 사진 파일을 지우려고 쓴다)
	 */
	List<String> findPhotoByWriter(String writer);

	/**
	 * 회원이 쓴 추천 글 모두 삭제 (회원 탈퇴 때 쓴다)
	 */
	void deleteByWriter(String writer);
}
