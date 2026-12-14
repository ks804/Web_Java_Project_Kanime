package kr.ac.kopo.recommend.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.recommend.vo.RecommendVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_recommend 추천 글 테이블 처리
 */
public class RecommendDAOImpl implements RecommendDAO {

	@Override
	public int countAll() {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql  = "select count(*) as cnt ";
			       sql += "  from t_recommend ";

			pstmt = conn.prepareStatement(sql);

			// 4단계 : count(*)는 항상 한 줄이 나온다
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
	public List<RecommendVO> findPage(int skip) {

		List<RecommendVO> recommendList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 최신 글(번호 큰 글)부터 세우고, skip개를 건너뛰고(offset) 10개만 가져온다(fetch next)
			//   예) 1페이지 : 0개 건너뛰고 10개, 2페이지 : 10개 건너뛰고 10개
			//   목록에는 내용이 필요 없어서 content는 빼고, 작성자 닉네임·권한은 t_member에서 같이 꺼낸다
			String sql  = "select r.no, r.title, r.photo, r.writer, m.nickname, m.role, ";
			       sql += "       to_char(r.reg_date, 'yyyy-mm-dd') as reg_date ";
			       sql += "  from t_recommend r, t_member m ";
			       sql += " where r.writer = m.id ";
			       sql += " order by r.no desc ";
			       sql += " offset ? rows fetch next 10 rows only ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, skip);

			// 4단계
			ResultSet rs = pstmt.executeQuery();

			while(rs.next()) {
				RecommendVO recommend = new RecommendVO();
				recommend.setNo(rs.getInt("no"));
				recommend.setTitle(rs.getString("title"));
				recommend.setPhoto(rs.getString("photo"));
				recommend.setWriter(rs.getString("writer"));
				recommend.setNickname(rs.getString("nickname"));
				recommend.setRole(rs.getString("role"));
				recommend.setRegDate(rs.getString("reg_date"));

				// 리스트 추가
				recommendList.add(recommend);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return recommendList;
	}

	@Override
	public RecommendVO findByNo(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql  = "select r.no, r.title, r.content, r.photo, r.writer, m.nickname, m.role, ";
			       sql += "       to_char(r.reg_date, 'yyyy-mm-dd hh24:mi') as reg_date, ";
			       sql += "       to_char(r.mod_date, 'yyyy-mm-dd hh24:mi') as mod_date ";
			       sql += "  from t_recommend r, t_member m ";
			       sql += " where r.writer = m.id ";
			       sql += "   and r.no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

			// 4단계 : 번호는 PK라서 결과는 0줄 또는 1줄이다
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				RecommendVO recommend = new RecommendVO();
				recommend.setNo(rs.getInt("no"));
				recommend.setTitle(rs.getString("title"));
				recommend.setContent(rs.getString("content"));
				recommend.setPhoto(rs.getString("photo"));
				recommend.setWriter(rs.getString("writer"));
				recommend.setNickname(rs.getString("nickname"));
				recommend.setRole(rs.getString("role"));
				recommend.setRegDate(rs.getString("reg_date"));
				recommend.setModDate(rs.getString("mod_date"));

				return recommend;
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		// 없는 번호이면 null
		return null;
	}

	@Override
	public void save(RecommendVO recommend) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 번호는 시퀀스, 작성일은 기본값(sysdate), 수정일은 비워 둔다
			//         사진을 올리지 않았으면 photo에 null이 들어간다
			String sql  = "insert into t_recommend(no, title, content, photo, writer) ";
			       sql += " values(seq_t_recommend_no.nextval, ?, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, recommend.getTitle());
			pstmt.setString(2, recommend.getContent());
			pstmt.setString(3, recommend.getPhoto());
			pstmt.setString(4, recommend.getWriter());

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
	public void update(RecommendVO recommend) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 제목·내용·사진을 바꾸고 수정일을 지금 시간으로 (수정일이 생기면 화면에 '· 수정됨'이 붙는다)
			String sql  = "update t_recommend ";
			       sql += "   set title = ?, content = ?, photo = ?, mod_date = sysdate ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, recommend.getTitle());
			pstmt.setString(2, recommend.getContent());
			pstmt.setString(3, recommend.getPhoto());
			pstmt.setInt(4, recommend.getNo());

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
	public void delete(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql  = "delete from t_recommend ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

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
	public List<String> findPhotoByWriter(String writer) {

		List<String> photoList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 사진이 있는 글의 사진 파일 이름만 꺼낸다
			String sql  = "select photo ";
			       sql += "  from t_recommend ";
			       sql += " where writer = ? ";
			       sql += "   and photo is not null ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, writer);

			// 4단계
			ResultSet rs = pstmt.executeQuery();

			while(rs.next()) {
				photoList.add(rs.getString("photo"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return photoList;
	}

	@Override
	public void deleteByWriter(String writer) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql  = "delete from t_recommend ";
			       sql += " where writer = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, writer);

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
