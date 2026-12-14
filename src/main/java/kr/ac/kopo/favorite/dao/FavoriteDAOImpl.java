package kr.ac.kopo.favorite.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_favorite 최애 애니 테이블 처리
 */
public class FavoriteDAOImpl implements FavoriteDAO {

	@Override
	public List<AnimeVO> findByMemberId(String memberId) {

		List<AnimeVO> favoriteList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 최애 테이블과 애니 테이블을 이어서 애니 정보를 꺼낸다
			//         f.no는 고른 순서라서, f.no 순으로 정렬하면 먼저 고른 애니가 앞에 온다
			String sql  = "select a.no, a.title, a.grade, a.poster ";
			       sql += "  from t_favorite f, t_anime a ";
			       sql += " where f.anime_no = a.no ";
			       sql += "   and f.member_id = ? ";
			       sql += " order by f.no ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			// 4단계
			ResultSet rs = pstmt.executeQuery();

			while(rs.next()) {
				AnimeVO anime = new AnimeVO();
				anime.setNo(rs.getInt("no"));
				anime.setTitle(rs.getString("title"));
				anime.setGrade(rs.getString("grade"));
				anime.setPoster(rs.getString("poster"));

				// 리스트 추가
				favoriteList.add(anime);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return favoriteList;
	}

	@Override
	public int countByMemberId(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql = "select count(*) as cnt from t_favorite where member_id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			// 4단계 : count(*)는 결과가 항상 한 줄이다
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return rs.getInt("cnt");
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return 0;
	}

	@Override
	public int countByMemberIdAndAnimeNo(String memberId, int animeNo) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : (회원, 애니)는 unique라서 결과는 0 또는 1이다
			String sql = "select count(*) as cnt from t_favorite where member_id = ? and anime_no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);
			pstmt.setInt(2, animeNo);

			// 4단계
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return rs.getInt("cnt");
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return 0;
	}

	@Override
	public void save(String memberId, int animeNo) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 번호는 시퀀스로 (번호가 고른 순서가 된다)
			String sql  = "insert into t_favorite(no, member_id, anime_no) ";
			       sql += " values(seq_t_favorite_no.nextval, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);
			pstmt.setInt(2, animeNo);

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
	public void delete(String memberId, int animeNo) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 회원 아이디도 조건에 넣어서, 로그인한 회원의 최애만 지워지게 한다
			String sql = "delete from t_favorite where member_id = ? and anime_no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);
			pstmt.setInt(2, animeNo);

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
	public void deleteByMemberId(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 회원 탈퇴할 때 회원을 지우기 전에 그 회원의 최애를 먼저 지운다 (외래키)
			String sql = "delete from t_favorite where member_id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			// 4단계
			pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}
	}
}
