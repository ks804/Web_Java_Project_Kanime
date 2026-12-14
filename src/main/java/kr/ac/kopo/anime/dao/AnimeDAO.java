package kr.ac.kopo.anime.dao;

import java.util.List;

import kr.ac.kopo.anime.vo.AnimeVO;

public interface AnimeDAO {

	/**
	 * 전체 애니 조회 (댓글 수 포함, 등록한 순서대로)
	 */
	List<AnimeVO> findAll();

	/**
	 * 검색어·장르·등급으로 애니 조회 (댓글 수 포함, 등록한 순서대로)
	 * 값이 null인 조건은 적용하지 않는다
	 */
	List<AnimeVO> findBySearch(String keyword, String genre, String grade);

	/**
	 * 애니 번호로 애니 하나 조회 (없는 번호이면 null)
	 */
	AnimeVO findByNo(int no);

	/**
	 * 새 애니에 쓸 번호를 시퀀스에서 하나 받는다
	 */
	int findNextNo();

	/**
	 * 새 애니 저장 (번호, 제목, 장르, 등급, 줄거리, 포스터 파일명)
	 */
	void save(AnimeVO anime);

	/**
	 * 애니 정보 수정 (제목, 장르, 등급, 줄거리, 포스터 파일명)
	 */
	void update(AnimeVO anime);
}
