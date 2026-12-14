package kr.ac.kopo.util;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Oracle DB에 접속해서 Connection 객체를 만들어 주는 클래스
 */
public class ConnectionFactory {

	public Connection getConnection() {

		Connection conn = null;
		try {

			// 1단계 : 드라이버 로딩
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// 2단계 : DB 접속 후 Connection객체 얻기
			String url 		= "jdbc:oracle:thin:@localhost:1521/FREE";
			String user 	= "hr";
			String password = "hr";

			conn = DriverManager.getConnection(url, user, password);

		} catch(Exception e) {
			e.printStackTrace();
		}

		return conn;
	}
}
