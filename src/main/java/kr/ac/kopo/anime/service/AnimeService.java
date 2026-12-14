package kr.ac.kopo.anime.service;

import java.util.List;

import kr.ac.kopo.anime.vo.AnimeVO;

public interface AnimeService {

	List<AnimeVO> getAnimeList();		// 전체 애니 목록 (댓글 수 포함)

	List<AnimeVO> searchAnimeList(String keyword, String genre, String grade);	// 검색·필터한 애니 목록 (null인 조건은 빼고)

	AnimeVO getAnimeByNo(int no);		// 애니 하나 (없는 번호이면 null)

	void addAnime(AnimeVO anime);		// 새 애니 저장 (저장한 뒤 anime에 새 번호가 들어 있다)

	void modifyAnime(AnimeVO anime);	// 애니 정보 수정
}
