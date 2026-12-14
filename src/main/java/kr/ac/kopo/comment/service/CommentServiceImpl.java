package kr.ac.kopo.comment.service;

import java.util.List;

import kr.ac.kopo.comment.dao.CommentDAO;
import kr.ac.kopo.comment.dao.CommentDAOImpl;
import kr.ac.kopo.comment.vo.CommentVO;

public class CommentServiceImpl implements CommentService {

	private CommentDAO commentDao;

	public CommentServiceImpl() {
		commentDao = new CommentDAOImpl();
	}

	@Override
	public List<CommentVO> getCommentListByMemberId(String memberId) {
		return commentDao.findByMemberId(memberId);
	}

	@Override
	public void addComment(CommentVO comment) {
		commentDao.save(comment);
	}

	@Override
	public void addReply(CommentVO comment) {
		// 번호를 먼저 받아 comment에 넣고 저장한다 (Controller가 comment.getNo()로 새 답글 번호를 알 수 있다)
		int no = commentDao.findNextNo();
		comment.setNo(no);
		commentDao.saveReply(comment);
	}

	@Override
	public List<CommentVO> getCommentListByAnimeNo(int animeNo, String loginId, int skip) {
		return commentDao.findByAnimeNo(animeNo, loginId, skip);
	}

	@Override
	public int getParentCommentCount(int animeNo) {
		return commentDao.countParentByAnimeNo(animeNo);
	}

	@Override
	public CommentVO getCommentByNo(int no) {
		return commentDao.findByNo(no);
	}

	@Override
	public void modifyComment(CommentVO comment) {
		commentDao.update(comment);
	}

	@Override
	public void removeComment(int no) {
		commentDao.delete(no);
	}

	@Override
	public String getLikeType(int commentNo, String memberId) {
		return commentDao.findLikeType(commentNo, memberId);
	}

	@Override
	public void addLike(int commentNo, String memberId, String likeType) {
		commentDao.saveLike(commentNo, memberId, likeType);
	}

	@Override
	public void modifyLike(int commentNo, String memberId, String likeType) {
		commentDao.updateLike(commentNo, memberId, likeType);
	}

	@Override
	public void removeLike(int commentNo, String memberId) {
		commentDao.deleteLike(commentNo, memberId);
	}

	@Override
	public void removeLikeByMemberId(String memberId) {
		commentDao.deleteLikeByMemberId(memberId);
	}

	@Override
	public void removeCommentByMemberId(String memberId) {
		commentDao.deleteByMemberId(memberId);
	}

	@Override
	public int getCommentCount(int animeNo, String memberId) {
		return commentDao.countByAnimeNoAndMemberId(animeNo, memberId);
	}

	@Override
	public int getWaitSecond(String memberId) {
		return commentDao.findWaitSecond(memberId);
	}

	@Override
	public int getAllCommentCount() {
		return commentDao.countAll();
	}

	@Override
	public int getAllLikeCount() {
		return commentDao.countAllLike();
	}

	@Override
	public void removeAllComment() {
		commentDao.deleteAll();
	}
}
