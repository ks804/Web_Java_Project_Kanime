package kr.ac.kopo.favorite.dao;

import java.util.List;

import kr.ac.kopo.anime.vo.AnimeVO;

/**
 * 최애 애니 (t_favorite) 처리
 * 최애 애니 목록은 애니 정보(번호, 제목, 등급, 포스터)를 보여 주는 것이라 AnimeVO로 돌려준다
 */
public interface FavoriteDAO {

	/**
	 * 이 회원이 고른 최애 애니 목록 (고른 순서대로)
	 */
	List<AnimeVO> findByMemberId(String memberId);

	/**
	 * 이 회원이 고른 최애 애니 수
	 */
	int countByMemberId(String memberId);

	/**
	 * 이 회원이 이 애니를 이미 골랐는지 (골랐으면 1, 아니면 0)
	 */
	int countByMemberIdAndAnimeNo(String memberId, int animeNo);

	/**
	 * 최애 애니 추가
	 */
	void save(String memberId, int animeNo);

	/**
	 * 최애 애니 빼기 (이 회원의 최애에서만 지운다)
	 */
	void delete(String memberId, int animeNo);

	/**
	 * 이 회원의 최애 애니 전부 삭제 (회원 탈퇴)
	 */
	void deleteByMemberId(String memberId);
}
