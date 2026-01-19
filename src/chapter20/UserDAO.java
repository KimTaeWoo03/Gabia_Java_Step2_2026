package chapter20;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

	private Connection con;
	private PreparedStatement pstmt;
	private ResultSet rs;

	// 드라이버 등록
	static {
		try {
			Class.forName("");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

	// 데이터 베이스 연결 메서드
	public Connection getConnection() {

		try {
			String url = "jdbc:oracle:thin:@localhost:1521:xe"; // 연결코드
			String user = "member"; // 사용자=데이터베이스
			String password = "12345"; // 비번

			con = DriverManager.getConnection(url, user, password);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return con;
	}//

	// 자원 반납
	public void close(Connection con, PreparedStatement pstmt) {

			try {
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (Exception e) {
				e.printStackTrace();
			} // try
	
	// Connection 자원 반납
	public void close(Connection con, PreparedStatement pstmt, ResultSet rs) {

		try {
			if (pstmt != null)
				pstmt.close();
			if (con != null)
				con.close();
			if (con != null)
				con.close();
		} catch (Exception e) {
			e.printStackTrace();
		} // try
	}//

	public UserDTO select(String userid) {
		// TODO Auto-generated method stub
		return null;
	}

	public int insert(UserDTO insertDto) {
		// TODO Auto-generated method stub
		return 0;
	}

}
	
