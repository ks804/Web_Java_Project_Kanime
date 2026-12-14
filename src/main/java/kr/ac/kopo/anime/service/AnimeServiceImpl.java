package kr.ac.kopo.anime.service;

import java.util.List;

import kr.ac.kopo.anime.dao.AnimeDAO;
import kr.ac.kopo.anime.dao.AnimeDAOImpl;
import kr.ac.kopo.anime.vo.AnimeVO;

public class AnimeServiceImpl implements AnimeService {

	private AnimeDAO animeDao;

	public AnimeServiceImpl() {
		animeDao = new AnimeDAOImpl();
	}

	@Override
	public List<AnimeVO> getAnimeList() {
		return animeDao.findAll();
	}

	@Override
	public List<AnimeVO> searchAnimeList(String keyword, String genre, String grade) {
		return animeDao.findBySearch(keyword, genre, grade);
	}

	@Override
	public AnimeVO getAnimeByNo(int no) {
		return animeDao.findByNo(no);
	}

	@Override
	public void addAnime(AnimeVO anime) {
		// 1. 새 번호를 먼저 받아서 anime에 넣는다 (Controller가 이 번호로 상세 화면으로 이동한다)
		int no = animeDao.findNextNo();
		anime.setNo(no);

		// 2. 저장
		animeDao.save(anime);
	}

	@Override
	public void modifyAnime(AnimeVO anime) {
		animeDao.update(anime);
	}
}
