package kr.ac.kopo.util;

import java.sql.Connection;
import java.sql.Statement;

/**
 * 다 쓴 Statement와 Connection을 닫아 주는 클래스
 */
public class JDBCClose {

	public static void close(Connection conn, Statement stmt) {
		// 5단계 : DB 연결 종료
		if(stmt != null) {
			try {
				stmt.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		if(conn != null) {
			try {
				conn.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
