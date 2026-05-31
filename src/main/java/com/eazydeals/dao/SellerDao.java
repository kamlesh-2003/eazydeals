package com.eazydeals.dao;

import com.eazydeals.entities.Seller;
import com.eazydeals.entities.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SellerDao {
    private final Connection con;

    public SellerDao(Connection con) {
        super();
        this.con = con;
    }

    public boolean saveUser(Seller user) {
        boolean flag = false;

        try {
            String query = "insert into seller(name, email, password, phone, gender, address, city, pincode, state) values(?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setString(1, user.getUserName());
            psmt.setString(2, user.getUserEmail());
            psmt.setString(3, user.getUserPassword());
            psmt.setString(4, user.getUserPhone());
            psmt.setString(5, user.getUserGender());
            psmt.setString(6, user.getUserAddress());
            psmt.setString(7, user.getUserCity());
            psmt.setString(8, user.getUserPincode());
            psmt.setString(9, user.getUserState());

            psmt.executeUpdate();
            flag = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return flag;
    }

    public Seller getUserByEmailPassword(String userEmail, String userPassword) {
        Seller user = null;
        try {
            String query = "select * from seller where email = ? and password = ?";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setString(1, userEmail);
            psmt.setString(2, userPassword);

            ResultSet set = psmt.executeQuery();
            while (set.next()) {
                user = new Seller();
                System.out.println("SellerDao running");
                System.out.println(set.getString("name"));
                user.setUserId(set.getInt("sellerid"));
                user.setUserName(set.getString("name"));
                user.setUserEmail(set.getString("email"));
                user.setUserPassword(set.getString("password"));
                user.setUserPhone(set.getString("phone"));
                user.setUserGender(set.getString("gender"));
                user.setDateTime(set.getTimestamp("registerdate"));
                user.setUserAddress(set.getString("address"));
                user.setUserCity(set.getString("city"));
                user.setUserPincode(set.getString("pincode"));
                user.setUserState(set.getString("state"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
    public Seller getSellerByName(String name) {

        Seller seller = null;

        try {
            String query = "SELECT * FROM seller WHERE name = ?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setString(1, name);

            ResultSet set = ps.executeQuery();

            if (set.next()) {
                seller = new Seller();

                seller.setUserId(set.getInt("sellerid"));
                seller.setUserName(set.getString("name"));
                seller.setUserEmail(set.getString("email"));
                seller.setUserPassword(set.getString("password"));
                seller.setUserPhone(set.getString("phone"));
                seller.setUserGender(set.getString("gender"));
                seller.setDateTime(set.getTimestamp("registerdate"));
                seller.setUserAddress(set.getString("address"));
                seller.setUserCity(set.getString("city"));
                seller.setUserPincode(set.getString("pincode"));
                seller.setUserState(set.getString("state"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return seller;
    }
    public int getSellerIdByName(String name) {

        int sellerId = -1; // default if not found

        try {
            String query = "SELECT sellerid FROM seller WHERE name = ?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                sellerId = rs.getInt("sellerid");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return sellerId;
    }

    public List<Seller> getAllUser() {
        List<Seller> list = new ArrayList<Seller>();
        try {
            String query = "select * from seller";
            Statement statement = this.con.createStatement();
            ResultSet set = statement.executeQuery(query);
            while (set.next()) {
                Seller user = new Seller();
                user.setUserId(set.getInt("sellerid"));
                user.setUserName(set.getString("name"));
                user.setUserEmail(set.getString("email"));
                user.setUserPassword(set.getString("password"));
                user.setUserPhone(set.getString("phone"));
                user.setUserGender(set.getString("gender"));
                user.setDateTime(set.getTimestamp("registerdate"));
                user.setUserAddress(set.getString("address"));
                user.setUserCity(set.getString("city"));
                user.setUserPincode(set.getString("pincode"));
                user.setUserState(set.getString("state"));

                list.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void updateUserAddresss(Seller user) {
        try {
            String query = "update seller set address = ?, city = ?, pincode = ?, state = ? where userid = ?";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setString(1, user.getUserAddress());
            psmt.setString(2, user.getUserCity());
            psmt.setString(3, user.getUserPincode());
            psmt.setString(4, user.getUserState());
            psmt.setInt(5, user.getUserId());

            psmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateUserPasswordByEmail(String password, String mail) {
        try {
            String query = "update seller set password = ? where email = ?";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setString(1, password);
            psmt.setString(2, mail);

            psmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateUser(Seller user) {
        try {
            String query = "update seller set name = ?, email = ?, phone = ?, gender = ?, address = ?, city = ?, pincode = ?, state = ? where sellerid = ?";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setString(1, user.getUserName());
            psmt.setString(2, user.getUserEmail());
            psmt.setString(3, user.getUserPhone());
            psmt.setString(4, user.getUserGender());
            psmt.setString(5, user.getUserAddress());
            psmt.setString(6, user.getUserCity());
            psmt.setString(7, user.getUserPincode());
            psmt.setString(8, user.getUserState());
            psmt.setInt(9, user.getUserId());

            psmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int userCount() {
        int count = 0;
        try {
            String query = "select count(*) from seller";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            rs.next();
            count = rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    public String getUserAddress(int uid) {
        String address = "";
        try {
            String query = "select address, city, pincode, state from seller where userid = ?";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setInt(1, uid);

            ResultSet rs = psmt.executeQuery();
            rs.next();
            address = rs.getString(1) + ", " + rs.getString(2) + "-" + rs.getString(3) + ", " + rs.getString(4);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return address;
    }
    public String getUserName(int uid) {
        String name = "";
        try {
            String query = "select name from seller where userid = ?";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setInt(1, uid);

            ResultSet rs = psmt.executeQuery();
            rs.next();
            name = rs.getString(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return name;
    }
    public String getUserEmail(int uid) {
        String email = "";
        try {
            String query = "select email from seller where userid = ?";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setInt(1, uid);

            ResultSet rs = psmt.executeQuery();
            rs.next();
            email = rs.getString(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return email;
    }
    public String getUserPhone(int uid) {
        String phone = "";
        try {
            String query = "select phone from seller where userid = ?";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setInt(1, uid);

            ResultSet rs = psmt.executeQuery();
            rs.next();
            phone = rs.getString(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return phone;
    }
    public void deleteUser(int uid) {
        try {
            String query = "delete from seller where sellerid= ?";
            PreparedStatement psmt = this.con.prepareStatement(query);
            psmt.setInt(1, uid);
            psmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<String> getAllEmail() {
        List<String> list = new ArrayList<>();
        try {
            String query = "select email from seller";
            Statement statement = this.con.createStatement();
            ResultSet set = statement.executeQuery(query);
            while (set.next()) {
                list.add(set.getString(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
