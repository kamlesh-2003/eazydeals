package com.eazydeals.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.eazydeals.entities.Admin;

public class AdminDao {
	
	private Connection con;
	
	public AdminDao(Connection con) {
		super();
		try {
			this.con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/eazydeals",
					"root",
					"root");
		}catch (Exception e){
			System.out.println("AdminDao Exception");
			e.printStackTrace();
		}
	}
	
	public boolean saveAdmin(Admin admin) {
		boolean flag = false;

		try {
			String query = "insert into admin(name, email, password, phone) values(?, ?, ?, ?)";
			PreparedStatement psmt = this.con.prepareStatement(query);
			psmt.setString(1, admin.getName());
			psmt.setString(2, admin.getEmail());
			psmt.setString(3, admin.getPassword());
			psmt.setString(4, admin.getPhone());

			psmt.executeUpdate();
			flag = true;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}
	public boolean rsaveAdmin(Admin admin) {

		boolean flag = false;

		try {

			String query = "insert into admin(name, email, password, phone, gender, address) values(?, ?, ?, ?, ?, ?)";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setString(1, admin.getName());
			psmt.setString(2, admin.getEmail());
			psmt.setString(3, admin.getPassword());
			psmt.setString(4, admin.getPhone());
			psmt.setString(5, admin.getGender());
			psmt.setString(6, admin.getAddress());

			psmt.executeUpdate();

			flag = true;

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return flag;
	}
	public Admin getAdminByEmailPassword(String email, String password) {
		Admin admin = null;
		try {
			String query = "select * from admin where email = ? and password = ?";
			PreparedStatement psmt = this.con.prepareStatement(query);
			psmt.setString(1, email);
			psmt.setString(2, password);
			System.out.println(email);
			System.out.println(password);
			ResultSet set = psmt.executeQuery();
			while (set.next()) {
				admin = new Admin();
				admin.setId(set.getInt("id"));
				admin.setName(set.getString("name"));
				admin.setEmail(set.getString("email"));
				admin.setPassword(set.getString("password"));
				admin.setPhone(set.getString("phone"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return admin;
	}
	public List<Admin> getAllAdmin(){
		List<Admin> list = new ArrayList<Admin>();
		try {
			
			String query = "select * from admin";
			Statement statement = this.con.createStatement();
			ResultSet rs = statement.executeQuery(query);
			while (rs.next()) {
				Admin admin = new Admin();
				admin.setId(rs.getInt("id"));
				admin.setName(rs.getString("name"));
				admin.setEmail(rs.getString("email"));
				admin.setPhone(rs.getString("phone"));
				admin.setPassword(rs.getString("password"));
				
				list.add(admin);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	public boolean deleteAdmin(int id) {
		boolean flag = false;
		try {
			String query = "delete from admin where id = ?";
			PreparedStatement psmt = this.con.prepareStatement(query);
			psmt.setInt(1, id);
			psmt.executeUpdate();
			flag = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	public Admin getAdminByEmail(String email) {
		System.out.println(email+"           email........");
		Admin admin = null;

		try {

			String query = "select * from admin where email=?";

			PreparedStatement psmt = this.con.prepareStatement(query);

			psmt.setString(1, email);

			ResultSet rs = psmt.executeQuery();

			if(rs.next()) {

				admin = new Admin();

				admin.setId(rs.getInt("id"));
				admin.setName(rs.getString("name"));
				admin.setEmail(rs.getString("email"));
				admin.setPhone(rs.getString("phone"));
				admin.setPassword(rs.getString("password"));
				admin.setGender(rs.getString("gender"));
				admin.setAddress(rs.getString("address"));
			}

		} catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("addminnnnnnn Dao");
		System.out.println(admin);
		return admin;
	}
}
