package kr.ac.kopo.anime.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.anime.vo.AnimeVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_anime 애니 테이블 처리
 */
public class AnimeDAOImpl implements AnimeDAO {

	@Override
	public List<AnimeVO> findAll() {

		List<AnimeVO> animeList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 등록한 순서(번호 순)로 조회
			//         댓글 수는 따로 저장하지 않고 t_comment에서 센다 (답글도 포함)
			String sql  = "select a.no, a.title, a.grade, a.poster, ";
			       sql += "       (select count(*) from t_comment c where c.anime_no = a.no) as comment_cnt ";
			       sql += "  from t_anime a ";
			       sql += " order by a.no ";

			pstmt = conn.prepareStatement(sql);

			// 4단계
			ResultSet rs = pstmt.executeQuery();

			while(rs.next()) {
				AnimeVO anime = new AnimeVO();
				anime.setNo(rs.getInt("no"));
				anime.setTitle(rs.getString("title"));
				anime.setGrade(rs.getString("grade"));
				anime.setPoster(rs.getString("poster"));
				anime.setCommentCnt(rs.getInt("comment_cnt"));

				// 리스트 추가
				animeList.add(anime);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return animeList;
	}

	@Override
	public List<AnimeVO> findBySearch(String keyword, String genre, String grade) {

		List<AnimeVO> animeList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 입력한 조건만 where 뒤에 and로 붙인다
			//         (where 1 = 1 은 항상 참이라서, 조건이 몇 개든 뒤에 and를 붙이기만 하면 된다)
			String sql  = "select a.no, a.title, a.grade, a.poster, ";
			       sql += "       (select count(*) from t_comment c where c.anime_no = a.no) as comment_cnt ";
			       sql += "  from t_anime a ";
			       sql += " where 1 = 1 ";

			// 검색어 : 제목이나 장르에 들어 있으면 찾는다
			//          (영문은 대소문자 구분 없이 찾으려고 양쪽을 모두 대문자로 바꿔서 비교한다. 예: lv → Lv.99)
			if(keyword != null) {
			       sql += "   and (upper(a.title) like upper(?) or upper(a.genre) like upper(?)) ";
			}

			// 장르 : '판타지/SF, 액션, 드라마'처럼 쉼표로 이어서 저장되어 있다
			//        앞에 ', ', 뒤에 ','를 붙이면 ', 판타지/SF, 액션, 드라마,'가 되고,
			//        그 안에 ', 액션,'이 있는지 찾으면 쉼표로 나눈 항목이 정확히 같은 애니만 찾을 수 있다
			if(genre != null) {
			       sql += "   and ', ' || a.genre || ',' like ? ";
			}

			// 등급 : 정확히 같은 등급만 찾는다
			if(grade != null) {
			       sql += "   and a.grade = ? ";
			}

			       sql += " order by a.no ";

			pstmt = conn.prepareStatement(sql);

			// ?에 값 넣기 : 위에서 붙인 조건 순서대로 1번부터 채운다 (loc++ 는 넣고 나서 1 증가)
			int loc = 1;
			if(keyword != null) {
				pstmt.setString(loc++, "%" + keyword + "%");		// 제목
				pstmt.setString(loc++, "%" + keyword + "%");		// 장르
			}
			if(genre != null) {
				pstmt.setString(loc++, "%, " + genre + ",%");
			}
			if(grade != null) {
				pstmt.setString(loc++, grade);
			}

			// 4단계
			ResultSet rs = pstmt.executeQuery();

			while(rs.next()) {
				AnimeVO anime = new AnimeVO();
				anime.setNo(rs.getInt("no"));
				anime.setTitle(rs.getString("title"));
				anime.setGrade(rs.getString("grade"));
				anime.setPoster(rs.getString("poster"));
				anime.setCommentCnt(rs.getInt("comment_cnt"));

				// 리스트 추가
				animeList.add(anime);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return animeList;
	}

	@Override
	public AnimeVO findByNo(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 상세 화면에 보여 줄 값을 모두 꺼낸다
			String sql  = "select no, title, genre, grade, story, poster ";
			       sql += "  from t_anime ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

			// 4단계 : 번호는 PK라서 결과는 0줄 또는 1줄이다
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				AnimeVO anime = new AnimeVO();
				anime.setNo(rs.getInt("no"));
				anime.setTitle(rs.getString("title"));
				anime.setGenre(rs.getString("genre"));
				anime.setGrade(rs.getString("grade"));
				anime.setStory(rs.getString("story"));
				anime.setPoster(rs.getString("poster"));

				return anime;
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
	public int findNextNo() {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 시퀀스에서 다음 번호를 하나 받는다
			//         (저장하기 전에 번호를 먼저 받아 두면, 저장한 뒤 그 번호의 상세 화면으로 바로 갈 수 있다)
			String sql = "select seq_t_anime_no.nextval as no from dual ";

			pstmt = conn.prepareStatement(sql);

			// 4단계
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return rs.getInt("no");
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		// 번호를 받지 못했으면 0 (0번 애니는 없다)
		return 0;
	}

	@Override
	public void save(AnimeVO anime) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 번호는 findNextNo()로 미리 받은 값을 쓴다
			String sql  = "insert into t_anime(no, title, genre, grade, story, poster) ";
			       sql += " values(?, ?, ?, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, anime.getNo());
			pstmt.setString(2, anime.getTitle());
			pstmt.setString(3, anime.getGenre());
			pstmt.setString(4, anime.getGrade());
			pstmt.setString(5, anime.getStory());
			pstmt.setString(6, anime.getPoster());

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
	public void update(AnimeVO anime) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 번호는 그대로 두고 나머지 정보를 모두 바꾼다
			String sql  = "update t_anime ";
			       sql += "   set title = ?, genre = ?, grade = ?, story = ?, poster = ? ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, anime.getTitle());
			pstmt.setString(2, anime.getGenre());
			pstmt.setString(3, anime.getGrade());
			pstmt.setString(4, anime.getStory());
			pstmt.setString(5, anime.getPoster());
			pstmt.setInt(6, anime.getNo());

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
