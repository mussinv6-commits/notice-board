package com.mbc.project.util;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.mbc.project.database.DBConnection;
import com.mbc.project.database.DBClose;


public class util {
	 
	// 제목이 길 경우 ...으로 출력하는 함수
	public static String dot3(String title) {
		String str = "";
		
		if(title.length() >= 35) {
			str = title.substring(0, 35);
			str += "...";
			
		}else {
			str = title.trim();
		}
		return str;
		
	}
	
	// 답글의 화살표 (arrow)와 공백을 추가하는 함수
	public static String arrow(int depth) {
		String rs = "<img src='./images/arrow.png' width='20px' height='20px'/>";
		String nbsp = "&nbsp;&nbsp;&nbsp;&nbsp;";
		
		String ts = "";
		for(int i = 0; i < depth; i++) {
			ts += nbsp;
			
		}
		return depth==0?"":ts+rs;
		
	}
	public static String getParentOwner(int ref) {
		String sql = " select id from bbs where ref = ? and step = 0 ";
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		String id = "";
		try {
			conn = DBConnection.getConnection();
			psmt = conn.prepareStatement(sql);
			psmt.setInt(1, ref);
			rs = psmt.executeQuery();
			if(rs.next()) {
				id = rs.getString("id");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBClose.close(conn, psmt, rs);
		}
		return id;
	}
	
	public static String viewContent(int depth, int ref) {
		String targetContent = "";
		
		if (depth > 0) {
			String sql = " select content from bbs where ref = ? and step = 0 ";
			Connection conn = null;
			PreparedStatement psmt = null;
			ResultSet rs = null;
			try {
				conn = DBConnection.getConnection();
				psmt = conn.prepareStatement(sql);
				psmt.setInt(1, ref);
				rs = psmt.executeQuery();
				if (rs.next()) {
					targetContent = rs.getString("content");
				}
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				DBClose.close(conn, psmt, rs);
			}
		}
		
		if (targetContent == null || targetContent.equals("")) {
			return "";
		}
		
		String str = targetContent.replaceAll("\\r\\n|\\r|\\n", " ");
		str = str.replaceAll("\"", "&quot;");
		if (str.length() > 100) {
			str = str.substring(0, 100) + "...";
		}
		return str.trim();
	}


}

