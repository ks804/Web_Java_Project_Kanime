package kr.ac.kopo.notice.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.notice.vo.NoticeVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_notice 공지 테이블 처리
 */
public class NoticeDAOImpl implements NoticeDAO {

	@Override
	public List<NoticeVO> findAll() {

		List<NoticeVO> noticeList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 최신순(번호 큰 순)으로 조회 (목록에는 내용이 필요 없어서 content는 빼고 꺼낸다)
			String sql  = "select no, title, ";
			       sql += "       to_char(reg_date, 'yyyy-mm-dd') as reg_date, ";
			       sql += "       to_char(mod_date, 'yyyy-mm-dd') as mod_date ";
			       sql += "  from t_notice ";
			       sql += " order by no desc ";

			pstmt = conn.prepareStatement(sql);

			// 4단계
			ResultSet rs = pstmt.executeQuery();

			while(rs.next()) {
				NoticeVO notice = new NoticeVO();
				notice.setNo(rs.getInt("no"));
				notice.setTitle(rs.getString("title"));
				notice.setRegDate(rs.getString("reg_date"));
				notice.setModDate(rs.getString("mod_date"));

				// 리스트 추가
				noticeList.add(notice);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return noticeList;
	}

	@Override
	public NoticeVO findByNo(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql  = "select no, title, content, writer, ";
			       sql += "       to_char(reg_date, 'yyyy-mm-dd hh24:mi') as reg_date, ";
			       sql += "       to_char(mod_date, 'yyyy-mm-dd hh24:mi') as mod_date ";
			       sql += "  from t_notice ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

			// 4단계 : 번호는 PK라서 결과는 0줄 또는 1줄이다
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				NoticeVO notice = new NoticeVO();
				notice.setNo(rs.getInt("no"));
				notice.setTitle(rs.getString("title"));
				notice.setContent(rs.getString("content"));
				notice.setWriter(rs.getString("writer"));
				notice.setRegDate(rs.getString("reg_date"));
				notice.setModDate(rs.getString("mod_date"));

				return notice;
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
	public void save(NoticeVO notice) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 번호는 findNextNo()로 미리 받은 값, 작성일은 기본값(sysdate), 수정일은 비워 둔다
			//         (번호를 미리 받는 것은 공지 알림(F-26)에 새 공지 번호가 필요해서)
			String sql  = "insert into t_notice(no, title, content, writer) ";
			       sql += " values(?, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, notice.getNo());
			pstmt.setString(2, notice.getTitle());
			pstmt.setString(3, notice.getContent());
			pstmt.setString(4, notice.getWriter());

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
	public int findNextNo() {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 시퀀스에서 다음 번호를 하나 받는다 (애니 등록(F-22)의 findNextNo와 같은 방법)
			String sql = "select seq_t_notice_no.nextval as no from dual ";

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

		// 번호를 받지 못했으면 0 (0번 공지는 없다)
		return 0;
	}

	@Override
	public void update(NoticeVO notice) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 제목·내용을 바꾸고 수정일을 지금 시간으로 (수정일이 생기면 화면에 '· 수정됨'이 붙는다)
			String sql  = "update t_notice ";
			       sql += "   set title = ?, content = ?, mod_date = sysdate ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, notice.getTitle());
			pstmt.setString(2, notice.getContent());
			pstmt.setInt(3, notice.getNo());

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
			String sql  = "delete from t_notice ";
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
}
