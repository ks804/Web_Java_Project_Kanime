package kr.ac.kopo.recommend.service;

import java.util.List;

import kr.ac.kopo.recommend.dao.RecommendDAO;
import kr.ac.kopo.recommend.dao.RecommendDAOImpl;
import kr.ac.kopo.recommend.vo.RecommendVO;

public class RecommendServiceImpl implements RecommendService {

	private RecommendDAO recommendDao;

	public RecommendServiceImpl() {
		recommendDao = new RecommendDAOImpl();
	}

	@Override
	public int getRecommendCount() {
		return recommendDao.countAll();
	}

	@Override
	public List<RecommendVO> getRecommendList(int skip) {
		return recommendDao.findPage(skip);
	}

	@Override
	public RecommendVO getRecommendByNo(int no) {
		return recommendDao.findByNo(no);
	}

	@Override
	public void addRecommend(RecommendVO recommend) {
		recommendDao.save(recommend);
	}

	@Override
	public void modifyRecommend(RecommendVO recommend) {
		recommendDao.update(recommend);
	}

	@Override
	public void removeRecommend(int no) {
		recommendDao.delete(no);
	}

	@Override
	public List<String> getPhotoListByWriter(String writer) {
		return recommendDao.findPhotoByWriter(writer);
	}

	@Override
	public void removeRecommendByWriter(String writer) {
		recommendDao.deleteByWriter(writer);
	}
}
