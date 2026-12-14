package kr.ac.kopo.favorite.service;

import java.util.List;

import kr.ac.kopo.anime.vo.AnimeVO;

public interface FavoriteService {

	List<AnimeVO> getFavoriteList(String memberId);			// 이 회원의 최애 애니 목록 (고른 순서대로)

	int getFavoriteCount(String memberId);					// 이 회원의 최애 애니 수

	boolean isFavorite(String memberId, int animeNo);		// 이 애니를 이미 골랐는지

	void addFavorite(String memberId, int animeNo);			// 최애 애니 추가

	void removeFavorite(String memberId, int animeNo);		// 최애 애니 빼기

	void removeFavoriteByMemberId(String memberId);			// 회원 탈퇴 : 이 회원의 최애 애니 전부 삭제
}
