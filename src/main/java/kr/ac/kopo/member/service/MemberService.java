package kr.ac.kopo.member.service;

import kr.ac.kopo.member.vo.MemberVO;

public interface MemberService {

	void addMember(MemberVO member);				// 회원가입
	MemberVO getMemberById(String id);				// 아이디로 회원 조회
	MemberVO getMemberByNickname(String nickname);	// 닉네임으로 회원 조회
	MemberVO login(String id, String password);		// 로그인 (맞으면 회원 정보, 틀리면 null)
	String getNicknameNextDate(String id);			// 닉네임을 다시 바꿀 수 있는 날짜 (지금 바꿀 수 있으면 null)
	void modifyNickname(MemberVO member);			// 닉네임 변경
	void modifyProfile(MemberVO member);			// 프로필 꾸미기 (프로필 사진, 배너 사진, 배너 색) (F-27)
	void removeMember(String id);					// 회원 탈퇴 (댓글·좋아요 기록을 먼저 지운 뒤에 부른다)
}
