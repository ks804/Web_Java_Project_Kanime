package kr.ac.kopo.comment.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import kr.ac.kopo.comment.vo.CommentVO;
import kr.ac.kopo.util.ConnectionFactory;
import kr.ac.kopo.util.JDBCClose;

/**
 * ORACLE DB에서 t_comment 댓글 테이블 처리
 */
public class CommentDAOImpl implements CommentDAO {

	@Override
	public List<CommentVO> findByMemberId(String memberId) {

		List<CommentVO> commentList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 내가 쓴 댓글을 애니 제목과 함께 최신순(번호 큰 순)으로 조회
			//         좋아요·싫어요 수는 따로 저장하지 않고 t_comment_like에서 센다
			String sql  = "select c.no, c.anime_no, a.title as anime_title, c.content, ";
			       sql += "       to_char(c.reg_date, 'yyyy-mm-dd hh24:mi') as reg_date, ";
			       sql += "       (select count(*) from t_comment_like l ";
			       sql += "         where l.comment_no = c.no and l.like_type = 'L') as like_cnt, ";
			       sql += "       (select count(*) from t_comment_like l ";
			       sql += "         where l.comment_no = c.no and l.like_type = 'D') as dislike_cnt ";
			       sql += "  from t_comment c, t_anime a ";
			       sql += " where c.anime_no = a.no ";
			       sql += "   and c.member_id = ? ";
			       sql += " order by c.no desc ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			// 4단계
			ResultSet rs = pstmt.executeQuery();

			while(rs.next()) {
				CommentVO comment = new CommentVO();
				comment.setNo(rs.getInt("no"));
				comment.setAnimeNo(rs.getInt("anime_no"));
				comment.setAnimeTitle(rs.getString("anime_title"));
				comment.setContent(rs.getString("content"));
				comment.setRegDate(rs.getString("reg_date"));
				comment.setLikeCnt(rs.getInt("like_cnt"));
				comment.setDislikeCnt(rs.getInt("dislike_cnt"));

				// 리스트 추가
				commentList.add(comment);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return commentList;
	}

	@Override
	public void save(CommentVO comment) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 번호는 시퀀스로, 작성일은 기본값 sysdate가 들어간다
			//         원댓글이라 parent_no는 넣지 않는다(null). 답글은 F-13에서 따로 만든다
			String sql  = "insert into t_comment(no, anime_no, member_id, content) ";
			       sql += " values(seq_t_comment_no.nextval, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, comment.getAnimeNo());
			pstmt.setString(2, comment.getMemberId());
			pstmt.setString(3, comment.getContent());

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
	public void saveReply(CommentVO comment) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 원댓글 저장(save)과 같고, parent_no에 원댓글 번호를 넣는 것만 다르다
			//         anime_no는 Controller에서 원댓글의 애니 번호를 넣어 준다 (원댓글과 같은 애니)
			//         번호는 findNextNo()로 미리 받은 값을 쓴다 (알림(F-26)에 새 답글 번호가 필요해서)
			String sql  = "insert into t_comment(no, anime_no, member_id, content, parent_no) ";
			       sql += " values(?, ?, ?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, comment.getNo());
			pstmt.setInt(2, comment.getAnimeNo());
			pstmt.setString(3, comment.getMemberId());
			pstmt.setString(4, comment.getContent());
			pstmt.setInt(5, comment.getParentNo());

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
			//         저장하기 전에 번호를 먼저 받아 두면, 답글 알림에 그 답글 번호를 넣을 수 있다
			String sql = "select seq_t_comment_no.nextval as no from dual ";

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

		// 번호를 받지 못했으면 0 (0번 댓글은 없다)
		return 0;
	}

	@Override
	public List<CommentVO> findByAnimeNo(int animeNo, String loginId, int skip) {

		List<CommentVO> commentList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 그 애니의 댓글·답글 중 한 페이지를 작성자 닉네임·권한, 좋아요·싫어요 수와 함께 조회
			//   묶음 : 원댓글 하나와 거기에 달린 답글들
			//          nvl(parent_no, no)는 원댓글이면 자기 번호, 답글이면 원댓글 번호라서 같은 묶음끼리 값이 같다
			//   p (페이지 나누기) : 이 페이지에 보여 줄 묶음 10개
			//       group_no : 묶음 번호 (= 원댓글 번호)
			//       last_no  : 그 묶음에서 가장 최근에 쓴 글(원댓글 또는 마지막 답글)의 번호 (번호가 클수록 최근)
			//       묶음을 오래된 것(last_no가 작은 것)부터 세우고, skip개를 건너뛰고(offset), 10개만 가져온다(fetch next)
			//       예) 묶음 23개 → 3페이지 : 0개 건너뛰고 가장 오래된 10개
			//                       2페이지 : 10개 건너뛰고 그다음 10개
			//                       1페이지 : 20개 건너뛰고 남은 최신 3개
			//       답글이 달리면 그 묶음의 last_no가 가장 커지므로 1페이지 맨 위로 올라간다
			//   my_like : 로그인한 회원(loginId)이 이 댓글에 누른 것 ('L', 'D', 안 눌렀으면 null)
			//             로그인하지 않았으면 loginId가 null이라 항상 null이 나온다
			//   정렬 : ① 묶음은 최근에 글이 쓰인 것(last_no가 큰 것)부터
			//          ② 묶음 안에서는 번호가 작은 것부터 → 원댓글이 답글보다 먼저 쓰여 번호가 작으므로
			//             원댓글이 맨 위에 오고, 답글은 그 아래에 오래된 순으로 온다
			String sql  = "select c.no, c.member_id, m.nickname, m.role, c.content, c.parent_no, ";
			       sql += "       to_char(c.reg_date, 'yyyy-mm-dd hh24:mi') as reg_date, ";
			       sql += "       (select count(*) from t_comment_like l ";
			       sql += "         where l.comment_no = c.no and l.like_type = 'L') as like_cnt, ";
			       sql += "       (select count(*) from t_comment_like l ";
			       sql += "         where l.comment_no = c.no and l.like_type = 'D') as dislike_cnt, ";
			       sql += "       (select l.like_type from t_comment_like l ";
			       sql += "         where l.comment_no = c.no and l.member_id = ?) as my_like ";
			       sql += "  from t_comment c, t_member m, ";
			       sql += "       (select nvl(parent_no, no) as group_no, max(no) as last_no ";
			       sql += "          from t_comment ";
			       sql += "         where anime_no = ? ";
			       sql += "         group by nvl(parent_no, no) ";
			       sql += "         order by last_no asc ";
			       sql += "         offset ? rows fetch next 10 rows only) p ";
			       sql += " where c.member_id = m.id ";
			       sql += "   and nvl(c.parent_no, c.no) = p.group_no ";
			       sql += " order by p.last_no desc, c.no asc ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, loginId);	// 첫 번째 ? : my_like의 회원 아이디
			pstmt.setInt(2, animeNo);		// 두 번째 ? : 애니 번호
			pstmt.setInt(3, skip);			// 세 번째 ? : 오래된 쪽에서 건너뛸 묶음 수

			// 4단계
			ResultSet rs = pstmt.executeQuery();

			while(rs.next()) {
				CommentVO comment = new CommentVO();
				comment.setNo(rs.getInt("no"));
				comment.setAnimeNo(animeNo);
				comment.setMemberId(rs.getString("member_id"));
				comment.setNickname(rs.getString("nickname"));
				comment.setRole(rs.getString("role"));
				comment.setContent(rs.getString("content"));
				comment.setParentNo(rs.getInt("parent_no"));		// 원댓글이면 null이라 0이 된다
				comment.setRegDate(rs.getString("reg_date"));
				comment.setLikeCnt(rs.getInt("like_cnt"));
				comment.setDislikeCnt(rs.getInt("dislike_cnt"));
				comment.setMyLike(rs.getString("my_like"));

				// 리스트 추가
				commentList.add(comment);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		return commentList;
	}

	@Override
	public CommentVO findByNo(int no) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 수정 화면에 보여 줄 애니 제목도 같이 꺼낸다
			String sql  = "select c.no, c.anime_no, a.title as anime_title, c.member_id, c.content, c.parent_no ";
			       sql += "  from t_comment c, t_anime a ";
			       sql += " where c.anime_no = a.no ";
			       sql += "   and c.no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, no);

			// 4단계 : 번호는 PK라서 결과는 0줄 또는 1줄이다
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				CommentVO comment = new CommentVO();
				comment.setNo(rs.getInt("no"));
				comment.setAnimeNo(rs.getInt("anime_no"));
				comment.setAnimeTitle(rs.getString("anime_title"));
				comment.setMemberId(rs.getString("member_id"));
				comment.setContent(rs.getString("content"));
				comment.setParentNo(rs.getInt("parent_no"));		// 원댓글이면 null이라 0이 된다

				return comment;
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
	public void update(CommentVO comment) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 내용만 바꾼다
			String sql  = "update t_comment set content = ? ";
			       sql += " where no = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, comment.getContent());
			pstmt.setInt(2, comment.getNo());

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

			// 3단계 : 댓글 하나를 지운다
			//         원댓글이면 달린 답글이, 그리고 좋아요/싫어요 기록이
			//         테이블을 만들 때 정한 on delete cascade로 같이 지워진다
			String sql  = "delete from t_comment ";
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
	public String findLikeType(int commentNo, String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : (댓글 번호, 회원 아이디)가 기본키라서 결과는 0줄 또는 1줄이다
			String sql  = "select like_type from t_comment_like ";
			       sql += " where comment_no = ? and member_id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, commentNo);
			pstmt.setString(2, memberId);

			// 4단계
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return rs.getString("like_type");
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 5단계
			JDBCClose.close(conn, pstmt);
		}

		// 누른 적이 없으면 null
		return null;
	}

	@Override
	public void saveLike(int commentNo, String memberId, String likeType) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계
			String sql  = "insert into t_comment_like(comment_no, member_id, like_type) ";
			       sql += " values(?, ?, ?) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, commentNo);
			pstmt.setString(2, memberId);
			pstmt.setString(3, likeType);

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
	public void updateLike(int commentNo, String memberId, String likeType) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 좋아요 ↔ 싫어요로 바꾼다
			String sql  = "update t_comment_like set like_type = ? ";
			       sql += " where comment_no = ? and member_id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, likeType);
			pstmt.setInt(2, commentNo);
			pstmt.setString(3, memberId);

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
	public void deleteLike(int commentNo, String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 누른 기록을 지운다 (취소)
			String sql  = "delete from t_comment_like ";
			       sql += " where comment_no = ? and member_id = ? ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, commentNo);
			pstmt.setString(2, memberId);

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
	public void deleteLikeByMemberId(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 이 회원이 다른 댓글에 누른 좋아요/싫어요 기록을 모두 지운다
			//         (t_comment_like의 member_id가 t_member를 가리키고 있어서, 회원보다 먼저 지워야 한다)
			String sql  = "delete from t_comment_like ";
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

	@Override
	public void deleteByMemberId(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 이 회원이 쓴 댓글·답글을 모두 지운다
			//         (t_comment의 member_id가 t_member를 가리키고 있어서, 회원보다 먼저 지워야 한다)
			//         지운 댓글에 달린 다른 회원의 답글과 좋아요/싫어요 기록은
			//         테이블을 만들 때 정한 on delete cascade로 같이 지워진다
			String sql  = "delete from t_comment ";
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

	@Override
	public int countParentByAnimeNo(int animeNo) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 이 애니의 원댓글 수를 센다 (원댓글 하나가 묶음 하나라서 원댓글 수 = 묶음 수, 답글은 세지 않는다)
			String sql  = "select count(*) as cnt from t_comment ";
			       sql += " where anime_no = ? and parent_no is null ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, animeNo);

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
	public int countByAnimeNoAndMemberId(int animeNo, String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 이 회원이 이 애니에 쓴 원댓글 수를 센다
			//         원댓글은 parent_no가 null이라서, 답글은 세지 않는다
			String sql  = "select count(*) as cnt from t_comment ";
			       sql += " where anime_no = ? and member_id = ? and parent_no is null ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, animeNo);
			pstmt.setString(2, memberId);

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
	public int findWaitSecond(String memberId) {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 최근 10초 안에 이 회원이 쓴 댓글·답글(애니 상관없이)이 있으면,
			//         다시 쓸 수 있을 때까지 남은 초를 구한다
			//         - 10/(24*60*60)은 10초를 '일' 단위로 나타낸 값이다 (날짜에 숫자를 더하면 '일' 단위로 더해진다)
			//         - 날짜끼리 빼면 '일' 단위 숫자가 나오므로 24*60*60을 곱해서 초로 바꾸고, round로 정수로 만든다
			//         - 10초 안에 쓴 글이 없으면 max(reg_date)가 null이라 결과도 null이 되고, getInt는 0을 돌려준다
			String sql  = "select round((max(reg_date) + 10/(24*60*60) - sysdate) * 24*60*60) as wait_sec ";
			       sql += "  from t_comment ";
			       sql += " where member_id = ? and reg_date > sysdate - 10/(24*60*60) ";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);

			// 4단계 : max()를 쓰면 결과가 항상 한 줄이다
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return rs.getInt("wait_sec");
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
	public int countAll() {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 원댓글과 답글을 모두 센다 (조건 없이 전부)
			String sql = "select count(*) as cnt from t_comment ";

			pstmt = conn.prepareStatement(sql);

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
	public int countAllLike() {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : 좋아요와 싫어요 기록을 모두 센다
			String sql = "select count(*) as cnt from t_comment_like ";

			pstmt = conn.prepareStatement(sql);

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
	public void deleteAll() {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 1, 2단계
			conn = new ConnectionFactory().getConnection();

			// 3단계 : t_comment를 조건 없이 모두 지운다
			//         답글(parent_no)과 좋아요/싫어요(t_comment_like)는 on delete cascade라서
			//         이 한 문장으로 같이 지워진다
			String sql = "delete from t_comment ";

			pstmt = conn.prepareStatement(sql);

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
