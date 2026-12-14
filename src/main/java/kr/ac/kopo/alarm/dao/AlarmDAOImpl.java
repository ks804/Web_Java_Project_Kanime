package kr.ac.kopo.alarm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.alarm.vo.AlarmVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_alarm 알림 테이블 처리
 */
public class AlarmDAOImpl implements AlarmDAO {

	@Override
	public int countUnread(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 이 회원이 받은 알림 중 읽지 않은('N') 것만 센다
			String sql  = "select count(*) as cnt ";
			       sql += "  from t_alarm ";
			       sql += " where member_id = ? ";
			       sql += "   and read_yn = 'N' ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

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
	public List<AlarmVO> findByMemberId(String memberId) {

		List<AlarmVO> alarmList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 이 회원이 받은 알림을 최신순(번호 큰 순)으로
			String sql  = "select no, alarm_type, message, read_yn, ";
			       sql += "       to_char(reg_date, 'yyyy-mm-dd hh24:mi') as reg_date ";
			       sql += "  from t_alarm ";
			       sql += " where member_id = ? ";
			       sql += " order by no desc ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			// 4단계
			ResultSet rs = pstmt.executeQuery();

			while(rs.next()) {
				AlarmVO alarm = new AlarmVO();
				alarm.setNo(rs.getInt("no"));
				alarm.setMemberId(memberId);
				alarm.setAlarmType(rs.getString("alarm_type"));
				alarm.setMessage(rs.getString("message"));
				alarm.setReadYn(rs.getString("read_yn"));
				alarm.setRegDate(rs.getString("reg_date"));

				// 리스트 추가
				alarmList.add(alarm);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return alarmList;
	}

	@Override
	public AlarmVO findByNo(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql  = "select no, member_id, alarm_type, comment_no, notice_no, message, link, read_yn, ";
			       sql += "       to_char(reg_date, 'yyyy-mm-dd hh24:mi') as reg_date ";
			       sql += "  from t_alarm ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

			// 4단계 : 번호는 PK라서 결과는 0줄 또는 1줄이다
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				AlarmVO alarm = new AlarmVO();
				alarm.setNo(rs.getInt("no"));
				alarm.setMemberId(rs.getString("member_id"));
				alarm.setAlarmType(rs.getString("alarm_type"));
				alarm.setCommentNo(rs.getInt("comment_no"));	// 공지 알림이면 null이라 0이 된다
				alarm.setNoticeNo(rs.getInt("notice_no"));		// 답글 알림이면 null이라 0이 된다
				alarm.setMessage(rs.getString("message"));
				alarm.setLink(rs.getString("link"));
				alarm.setReadYn(rs.getString("read_yn"));
				alarm.setRegDate(rs.getString("reg_date"));

				return alarm;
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
	public void saveReplyAlarm(AlarmVO alarm) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 번호는 시퀀스, 종류는 'R'(답글), 읽음은 기본값('N'), 날짜는 기본값(sysdate)
			String sql  = "insert into t_alarm(no, member_id, alarm_type, comment_no, message, link) ";
			       sql += " values(seq_t_alarm_no.nextval, ?, 'R', ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, alarm.getMemberId());
			pstmt.setInt(2, alarm.getCommentNo());
			pstmt.setString(3, alarm.getMessage());
			pstmt.setString(4, alarm.getLink());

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
	public void saveNoticeAlarm(int noticeNo, String message, String link, String writerId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : insert ... select 로 회원 수만큼 한 번에 저장한다
			//   t_member에서 공지를 쓴 관리자(writerId)를 뺀 회원을 모두 꺼내서, 회원마다 알림 한 줄씩 넣는다
			//   예) 회원이 5명이고 관리자가 공지를 쓰면 → 관리자를 뺀 4명에게 알림 4줄
			String sql  = "insert into t_alarm(no, member_id, alarm_type, notice_no, message, link) ";
			       sql += "select seq_t_alarm_no.nextval, id, 'N', ?, ?, ? ";
			       sql += "  from t_member ";
			       sql += " where id <> ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, noticeNo);
			pstmt.setString(2, message);
			pstmt.setString(3, link);
			pstmt.setString(4, writerId);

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
	public void updateRead(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql  = "update t_alarm ";
			       sql += "   set read_yn = 'Y' ";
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
	public void updateReadAll(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 이 회원의 읽지 않은 알림을 모두 읽음으로
			String sql  = "update t_alarm ";
			       sql += "   set read_yn = 'Y' ";
			       sql += " where member_id = ? ";
			       sql += "   and read_yn = 'N' ";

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

	@Override
	public void deleteRead(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 이 회원의 알림 중 읽은('Y') 것만 지운다
			String sql  = "delete from t_alarm ";
			       sql += " where member_id = ? ";
			       sql += "   and read_yn = 'Y' ";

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

	@Override
	public void deleteByMemberId(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql  = "delete from t_alarm ";
			       sql += " where member_id = ? ";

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
