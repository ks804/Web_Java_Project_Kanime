package kr.ac.kopo.member.dao;

import kr.ac.kopo.member.vo.MemberVO;

public interface MemberDAO {

	/**
	 * 회원 저장 (회원가입)
	 */
	void save(MemberVO member);

	/**
	 * 아이디로 회원 조회 (없으면 null)
	 */
	MemberVO findById(String id);

	/**
	 * 닉네임으로 회원 조회 (없으면 null)
	 */
	MemberVO findByNickname(String nickname);

	/**
	 * 아이디와 비밀번호가 둘 다 맞는 회원 조회 (로그인, 틀리면 null)
	 */
	MemberVO findByIdAndPassword(String id, String password);

	/**
	 * 최근 7일 안에 닉네임을 바꾼 회원이면 다시 바꿀 수 있는 날짜('yyyy-mm-dd hh24:mi') 조회
	 * (한 번도 안 바꿨거나 7일이 지났으면 null → 지금 바꿀 수 있다)
	 */
	String findNicknameNextDate(String id);

	/**
	 * 닉네임 수정 (바꾼 날짜도 지금 시각으로 기록한다)
	 */
	void updateNickname(MemberVO member);

	/**
	 * 프로필 수정 (프로필 사진, 배너 사진, 배너 색) (F-27)
	 */
	void updateProfile(MemberVO member);

	/**
	 * 회원 삭제 (회원 탈퇴, 이 회원의 댓글과 좋아요/싫어요 기록을 먼저 지운 뒤에 부른다)
	 */
	void delete(String id);
}
