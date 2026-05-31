package com.eazydeals.servlets;

import com.eazydeals.dao.SellerDao;
import com.eazydeals.entities.Seller;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.eazydeals.dao.UserDao;
import com.eazydeals.entities.Message;
import com.eazydeals.entities.User;
import com.eazydeals.helper.ConnectionProvider;

public class UpdateUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String op = request.getParameter("operation");
		HttpSession session = request.getSession();
		User oldUser = (User) session.getAttribute("activeUser");
		Seller soldUser = (Seller) session.getAttribute("activeSeller");
		UserDao userDao = new UserDao(ConnectionProvider.getConnection());
		System.out.println("users reqqqqqqqqqqqqqq commings");
		if (op.trim().equals("changeAddress")) {
			try {
				String userAddress = request.getParameter("user_address");
				String userCity = request.getParameter("city");
				String userPincode = request.getParameter("pincode");
				String userState = request.getParameter("state");

				User user = new User();
				user.setUserId(oldUser.getUserId());
				user.setUserName(oldUser.getUserName());
				user.setUserEmail(oldUser.getUserEmail());
				user.setUserPassword(oldUser.getUserPassword());
				user.setUserPhone(oldUser.getUserPhone());
				user.setUserGender(oldUser.getUserGender());
				user.setDateTime(oldUser.getDateTime());
				user.setUserAddress(userAddress);
				user.setUserCity(userCity);
				user.setUserPincode(userPincode);
				user.setUserState(userState);

				userDao.updateUserAddresss(user);
				session.setAttribute("activeUser", user);
				response.sendRedirect("checkout.jsp");

			} catch (Exception e) {
				e.printStackTrace();
			}
		} else if (op.trim().equals("updateUser")) {
			try {
				String userName = request.getParameter("name");
				String userEmail = request.getParameter("email");
				String userPhone = request.getParameter("mobile_no");
				String userGender = request.getParameter("gender");
				String userAddress = request.getParameter("address");
				String userCity = request.getParameter("city");
				String userPincode = request.getParameter("pincode");
				String userState = request.getParameter("state");

				User user = new User(userName, userEmail, userPhone, userGender, userAddress, userCity, userPincode,
						userState);
				user.setUserId(oldUser.getUserId());
				user.setUserPassword(oldUser.getUserPassword());
				user.setDateTime(oldUser.getDateTime());

				userDao.updateUser(user);
				session.setAttribute("activeUser", user);
				Message message = new Message("User information updated successfully!!", "success", "alert-success");
				session.setAttribute("message", message);
				response.sendRedirect("profile.jsp");

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else if (op.trim().equals("supdateUser")) {
			try {
				String userName = request.getParameter("name");
				String userEmail = request.getParameter("email");
				String userPhone = request.getParameter("mobile_no");
				String userGender = request.getParameter("gender");
				String userAddress = request.getParameter("address");
				String userCity = request.getParameter("city");
				String userPincode = request.getParameter("pincode");
				String userState = request.getParameter("state");
				System.out.println(userCity+"    selllllllerrrrrrrrrr");
				Seller user = new Seller(userName, userEmail, userPhone, userGender, userAddress, userCity, userPincode,
						userState);
				System.out.println(user);
				user.setUserId(soldUser.getUserId());
				System.out.println(soldUser.getUserId()+"     sellerrrrrrr id");
				user.setUserPassword(soldUser.getUserPassword());
				user.setDateTime(soldUser.getDateTime());

				userDao.supdateUser(user);
				session.setAttribute("activeSeller", user);
				Message message = new Message("User information updated successfully!!", "success", "alert-success");
				session.setAttribute("message", message);
				response.sendRedirect("Sellerprofile.jsp");

			} catch (Exception e) {
				e.printStackTrace();
			}
		} else if (op.trim().equals("deleteUser")) {
			int uid = Integer.parseInt(request.getParameter("uid"));
			userDao.deleteUser(uid);
			response.sendRedirect("display_users.jsp");
		} else if (op.trim().equals("deleteSeller")) {
			System.out.println("yea here req comming");
			int uid = Integer.parseInt(request.getParameter("uid"));
			SellerDao sellerDao = new SellerDao(ConnectionProvider.getConnection());
			sellerDao.deleteUser(uid);
			response.sendRedirect("display_seller.jsp");
		}
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doPost(req, resp);
	}

}
