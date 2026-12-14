package kr.ac.kopo.member.service;

import kr.ac.kopo.member.dao.MemberDAO;
import kr.ac.kopo.member.dao.MemberDAOImpl;
import kr.ac.kopo.member.vo.MemberVO;

public class MemberServiceImpl implements MemberService {

	private MemberDAO memberDao;

	public MemberServiceImpl() {
		memberDao = new MemberDAOImpl();
	}

	@Override
	public void addMember(MemberVO member) {
		memberDao.save(member);
	}

	@Override
	public MemberVO getMemberById(String id) {
		return memberDao.findById(id);
	}

	@Override
	public MemberVO getMemberByNickname(String nickname) {
		return memberDao.findByNickname(nickname);
	}

	@Override
	public MemberVO login(String id, String password) {
		return memberDao.findByIdAndPassword(id, password);
	}

	@Override
	public String getNicknameNextDate(String id) {
		return memberDao.findNicknameNextDate(id);
	}

	@Override
	public void modifyNickname(MemberVO member) {
		memberDao.updateNickname(member);
	}

	@Override
	public void modifyProfile(MemberVO member) {
		memberDao.updateProfile(member);
	}

	@Override
	public void removeMember(String id) {
		memberDao.delete(id);
	}
}
