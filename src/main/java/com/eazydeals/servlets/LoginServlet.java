package com.eazydeals.servlets;

import com.eazydeals.dao.SellerDao;
import com.eazydeals.entities.Seller;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

import com.eazydeals.dao.AdminDao;
import com.eazydeals.dao.UserDao;
import com.eazydeals.entities.Admin;
import com.eazydeals.entities.Message;
import com.eazydeals.entities.User;
import com.eazydeals.helper.ConnectionProvider;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String login = request.getParameter("login");
		String LoginAs =request.getParameter("role");
		System.out.println(LoginAs);

		if (login.trim().equals("user")) {
			try {
				String userEmail = request.getParameter("user_email");
				String userPassword = request.getParameter("user_password");

				// getting user through entered email and passsword
				UserDao userDao = new UserDao(ConnectionProvider.getConnection());
				SellerDao sellerDao = new SellerDao(ConnectionProvider.getConnection());
				if(LoginAs.equals("USER")) {
					User user = userDao.getUserByEmailPassword(userEmail, userPassword);
					HttpSession session = request.getSession();
					if (user != null) {
						session.setAttribute("activeUser", user);
						response.sendRedirect("index.jsp");
					} else {
						Message message = new Message("Invalid details! Try again!!", "error", "alert-danger");
						session.setAttribute("message", message);
						response.sendRedirect("login.jsp");
					}
				} else if (LoginAs.equals("SELLER")) {
					Seller seller = sellerDao.getUserByEmailPassword(userEmail,userPassword);
					HttpSession session = request.getSession();
					if (seller != null) {

						session.setAttribute("activeSeller", seller);
						System.out.println(session.getAttribute("activeSeller"));
						response.sendRedirect("seller-dashboard.jsp");
					} else {
						Message message = new Message("Invalid details! Try again!!", "error", "alert-danger");
						session.setAttribute("message", message);
						response.sendRedirect("login.jsp");
					}
				}

				// storing current user in session


			} catch (Exception e) {
				e.printStackTrace();
			}
		} else if (login.trim().equals("admin")) {
			try {
				String userName = request.getParameter("email");
				String password = request.getParameter("password");

				AdminDao adminDao = new AdminDao(ConnectionProvider.getConnection());
				Admin admin = adminDao.getAdminByEmailPassword(userName, password);
				
				HttpSession session = request.getSession();
				if (admin != null) {
					session.setAttribute("activeAdmin", admin);
					response.sendRedirect("admin.jsp");
				} else {
					Message message = new Message("Invalid details! Try again!!", "error", "alert-danger");
					session.setAttribute("message", message);
					response.sendRedirect("adminlogin.jsp");
                }
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

}
