package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class DAO {
	Scanner sc = new Scanner(System.in);
	PreparedStatement pmpt = null;
	Connection conn = null;
	ResultSet rs = null;
	int result = 0;

	public void getConn() {

		try {

			Class.forName("oracle.jdbc.driver.OracleDriver");

			String url = "jdbc:oracle:thin:@project-db-cgi.smhrd.com:1524:xe";

			String user = "sc_24K_bigdata31_p1_3";

			String password = "smhrd3";

			conn = DriverManager.getConnection(url, user, password);

		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	// 난이도에 따른 테이블을 불러오는 메소드
	public ArrayList<DTO> word(String Level) {
		ArrayList<DTO> dto = new ArrayList<DTO>();

		String sql = null;
		try {
			getConn();
				switch (Level) {
				case "초급":
					sql = "select NAME from EASY";
					break;
				case "중급":
					sql = "select NAME from MIDDLE";
					break;
				case "상급":
					sql = "select NAME from HARD";
					break;
				default:
				}
			pmpt = conn.prepareStatement(sql);
			rs = pmpt.executeQuery();

			while (rs.next()) {

				dto.add(new DTO(rs.getNString("name")));

			}

		}catch(

	SQLException e)
	{
		e.printStackTrace();
	}

	finally
	{
		try {
			if (rs != null)
				rs.close();
			if (pmpt != null)
				pmpt.close();
			if (conn != null)
				conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	return dto;
	}

	public DTO hint(DTO dto, String Level) {

		DTO dto2 = null;
		
		try {
			getConn();
			String sql = null;

			switch (Level) {
			case "초급":
				sql = "select EX,NAME from EASY where name =?";
				break;
			case "중급":
				sql = "select EX,NAME from MIDDLE where name =?";
				break;
			case "상급":
				sql = "select EX,NAME from HARD where name =?";
				break;
			default:
			}

			pmpt = conn.prepareStatement(sql);

			pmpt.setString(1, dto.getName());

			rs = pmpt.executeQuery();

			while (rs.next()) {

				dto2 = new DTO();
				dto2.setEx(rs.getNString("ex"));

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		finally {
			try {
				if (rs != null)
					rs.close();
				if (pmpt != null)
					pmpt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

		return dto2;
	}
}
