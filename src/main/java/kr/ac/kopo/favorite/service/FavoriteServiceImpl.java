package kr.ac.kopo.favorite.service;

import java.util.List;

import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.favorite.dao.FavoriteDAO;
import kr.ac.kopo.favorite.dao.FavoriteDAOImpl;

public class FavoriteServiceImpl implements FavoriteService {

	private FavoriteDAO favoriteDao;

	public FavoriteServiceImpl() {
		favoriteDao = new FavoriteDAOImpl();
	}

	@Override
	public List<AnimeVO> getFavoriteList(String memberId) {
		return favoriteDao.findByMemberId(memberId);
	}

	@Override
	public int getFavoriteCount(String memberId) {
		return favoriteDao.countByMemberId(memberId);
	}

	@Override
	public boolean isFavorite(String memberId, int animeNo) {
		// 개수가 1이면 이미 고른 애니
		return favoriteDao.countByMemberIdAndAnimeNo(memberId, animeNo) > 0;
	}

	@Override
	public void addFavorite(String memberId, int animeNo) {
		favoriteDao.save(memberId, animeNo);
	}

	@Override
	public void removeFavorite(String memberId, int animeNo) {
		favoriteDao.delete(memberId, animeNo);
	}

	@Override
	public void removeFavoriteByMemberId(String memberId) {
		favoriteDao.deleteByMemberId(memberId);
	}
}
