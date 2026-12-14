package kr.ac.kopo.recommend.service;

import java.util.List;

import kr.ac.kopo.recommend.vo.RecommendVO;

public interface RecommendService {

	/**
	 * 전체 추천 글 수
	 */
	int getRecommendCount();

	/**
	 * 추천 글 목록 한 페이지 (최신 글부터, skip개를 건너뛰고 10개)
	 */
	List<RecommendVO> getRecommendList(int skip);

	/**
	 * 추천 글 하나 (없는 번호이면 null)
	 */
	RecommendVO getRecommendByNo(int no);

	/**
	 * 추천 글 작성
	 */
	void addRecommend(RecommendVO recommend);

	/**
	 * 추천 글 수정
	 */
	void modifyRecommend(RecommendVO recommend);

	/**
	 * 추천 글 삭제
	 */
	void removeRecommend(int no);

	/**
	 * 회원이 쓴 추천 글의 사진 파일 이름 목록 (회원 탈퇴)
	 */
	List<String> getPhotoListByWriter(String writer);

	/**
	 * 회원이 쓴 추천 글 모두 삭제 (회원 탈퇴)
	 */
	void removeRecommendByWriter(String writer);
}
