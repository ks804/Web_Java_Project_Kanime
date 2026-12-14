package kr.ac.kopo.member.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_member 회원 테이블 처리
 */
public class MemberDAOImpl implements MemberDAO {

	@Override
	public void save(MemberVO member) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : role은 기본값 'U', reg_date는 기본값 sysdate가 들어간다
			String sql  = "insert into t_member(id, password, nickname) ";
			       sql += " values(?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, member.getId());
			pstmt.setString(2, member.getPassword());
			pstmt.setString(3, member.getNickname());

			// 4단계
			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}
	}

	@Override
	public MemberVO findById(String id) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 비밀번호는 꺼내지 않는다. 가입일은 날짜만 보이게 'yyyy-mm-dd' 모양으로 꺼낸다
			//        프로필 사진·배너 사진·배너 색도 같이 꺼낸다 (내 정보, 프로필 꾸미기, 회원 탈퇴에서 쓴다) (F-27)
			String sql  = "select id, nickname, role, to_char(reg_date, 'yyyy-mm-dd') as reg_date, ";
			       sql += "       profile_photo, banner_photo, banner_color ";
			       sql += "  from t_member ";
			       sql += " where id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, id);

			// 4단계
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				MemberVO member = new MemberVO();
				member.setId(rs.getString("id"));
				member.setNickname(rs.getString("nickname"));
				member.setRole(rs.getString("role"));
				member.setRegDate(rs.getString("reg_date"));
				member.setProfilePhoto(rs.getString("profile_photo"));
				member.setBannerPhoto(rs.getString("banner_photo"));
				member.setBannerColor(rs.getString("banner_color"));

				return member;
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return null;
	}

	@Override
	public MemberVO findByNickname(String nickname) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 프로필 사진·배너 사진·배너 색도 같이 꺼낸다 (작성자 이름을 눌러 보는 프로필 화면에서 쓴다) (F-27)
			String sql  = "select id, nickname, role, reg_date, ";
			       sql += "       profile_photo, banner_photo, banner_color ";
			       sql += "  from t_member ";
			       sql += " where nickname = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, nickname);

			// 4단계
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				MemberVO member = new MemberVO();
				member.setId(rs.getString("id"));
				member.setNickname(rs.getString("nickname"));
				member.setRole(rs.getString("role"));
				member.setRegDate(rs.getString("reg_date"));
				member.setProfilePhoto(rs.getString("profile_photo"));
				member.setBannerPhoto(rs.getString("banner_photo"));
				member.setBannerColor(rs.getString("banner_color"));

				return member;
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return null;
	}

	@Override
	public MemberVO findByIdAndPassword(String id, String password) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 아이디와 비밀번호가 둘 다 맞는 회원만 찾는다 (비밀번호는 꺼내지 않는다)
			String sql  = "select id, nickname, role, reg_date ";
			       sql += "  from t_member ";
			       sql += " where id = ? and password = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, id);
			pstmt.setString(2, password);

			// 4단계
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				MemberVO member = new MemberVO();
				member.setId(rs.getString("id"));
				member.setNickname(rs.getString("nickname"));
				member.setRole(rs.getString("role"));
				member.setRegDate(rs.getString("reg_date"));

				return member;
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return null;
	}

	@Override
	public String findNicknameNextDate(String id) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 닉네임을 바꾼 날짜가 최근 7일 안(sysdate - 7 보다 뒤)이면 '바꾼 날짜 + 7일'을 꺼낸다
			//        한 번도 안 바꿨거나(null) 7일이 지났으면 조회되는 줄이 없다
			String sql  = "select to_char(nick_mod_date + 7, 'yyyy-mm-dd hh24:mi') as next_date ";
			       sql += "  from t_member ";
			       sql += " where id = ? ";
			       sql += "   and nick_mod_date > sysdate - 7 ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, id);

			// 4단계
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return rs.getString("next_date");
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}

		return null;
	}

	@Override
	public void updateNickname(MemberVO member) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 닉네임을 바꾸고, 바꾼 날짜를 지금 시각(sysdate)으로 기록한다
			//        댓글은 t_member의 닉네임을 그때그때 가져오므로 예전 댓글에도 새 닉네임이 보인다
			String sql  = "update t_member ";
			       sql += "   set nickname = ?, nick_mod_date = sysdate ";
			       sql += " where id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, member.getNickname());
			pstmt.setString(2, member.getId());

			// 4단계
			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	@Override
	public void updateProfile(MemberVO member) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 프로필 사진·배너 사진 파일 이름과 배너 색을 바꾼다 (사진이 없으면 null을 넣는다) (F-27)
			String sql  = "update t_member ";
			       sql += "   set profile_photo = ?, banner_photo = ?, banner_color = ? ";
			       sql += " where id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, member.getProfilePhoto());
			pstmt.setString(2, member.getBannerPhoto());
			pstmt.setString(3, member.getBannerColor());
			pstmt.setString(4, member.getId());

			// 4단계
			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}

	@Override
	public void delete(String id) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 회원 한 명을 지운다
			//        이 회원의 댓글과 좋아요/싫어요 기록이 남아 있으면 DB가 삭제를 막으므로(외래키),
			//        Controller에서 그 기록들을 먼저 지운 뒤에 부른다
			String sql  = "delete from t_member ";
			       sql += " where id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, id);

			// 4단계
			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCClose.close(conn, pstmt);
		}
	}
}
