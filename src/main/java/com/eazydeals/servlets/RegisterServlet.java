package com.eazydeals.servlets;

import com.eazydeals.dao.SellerDao;
import com.eazydeals.entities.Seller;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;

import com.eazydeals.dao.UserDao;
import com.eazydeals.entities.Message;
import com.eazydeals.entities.User;
import com.eazydeals.helper.ConnectionProvider;
import com.eazydeals.helper.MailMessenger;

public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

					String role1 = request.getParameter("role");
			System.out.println(role1);
			if(role1.equals("USER")) {
				String userName = request.getParameter("user_name");
				String userEmail = request.getParameter("user_email");
				String userPassword = request.getParameter("user_password");
				String userPhone = request.getParameter("user_mobile_no");
				String userGender = request.getParameter("gender");
				String userAddress = request.getParameter("user_address");
				String userCity = request.getParameter("city");
				String userPincode = request.getParameter("pincode");
				String userState = request.getParameter("state");

				User user = new User(userName, userEmail, userPassword, userPhone, userGender, userAddress, userCity, userPincode, userState);
				System.out.println("kkkkkkkkkkkkkkkkkkkkkkkkkkkkk");
				Connection connection = DriverManager.getConnection(
						"jdbc:mysql://localhost:3306/eazydeals",
						"root",
						"root");
				System.out.println("yyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyy");
				UserDao userDao = new UserDao(connection);
				boolean flag = userDao.saveUser(user);

				HttpSession session = request.getSession();
				Message message;
				if (flag) {
					message = new Message("Registration Successful !!", "success", "alert-success");
					MailMessenger.successfullyRegister(userName, userEmail);
				} else {
					message = new Message("Something went wrong! Try again!!", "error", "alert-danger");
				}
				session.setAttribute("message", message);
				response.sendRedirect("register.jsp");
			}
			else{
				String sellerName = request.getParameter("user_name");
				String sellerEmail = request.getParameter("user_email");
				String sellerPassword = request.getParameter("user_password");
				String sellerPhone = request.getParameter("user_mobile_no");
				String sellerGender = request.getParameter("gender");
				String sellerAddress = request.getParameter("user_address");
				String sellerCity = request.getParameter("city");
				String sellerPincode = request.getParameter("pincode");
				String sellerState = request.getParameter("state");

				Seller seller = new Seller(sellerName, sellerEmail, sellerPassword, sellerPhone, sellerGender, sellerAddress, sellerCity, sellerPincode, sellerState);
				System.out.println("kkkkkkkkkkkkkkkkkkkkkkkkkkkkk");
				Connection connection = DriverManager.getConnection(
						"jdbc:mysql://localhost:3306/eazydeals",
						"root",
						"root");
				System.out.println("yyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyy");
				SellerDao sellerDao = new SellerDao(connection);
				boolean flag = sellerDao.saveUser(seller);

				HttpSession session = request.getSession();
				Message message;
				if (flag) {
					message = new Message("Registration Successful !!", "success", "alert-success");
					MailMessenger.successfullyRegister(sellerName, sellerEmail);
				} else {
					message = new Message("Something went wrong! Try again!!", "error", "alert-danger");
				}
				session.setAttribute("message", message);
				response.sendRedirect("register.jsp");
			}

        } catch (Exception e) {
			e.printStackTrace();

			HttpSession session = request.getSession();
			Message message = new Message(
					"Registration failed due to server error!",
					"error",
					"alert-danger"
			);
			session.setAttribute("message", message);

			response.sendRedirect("register.jsp");
		}


	}

}
