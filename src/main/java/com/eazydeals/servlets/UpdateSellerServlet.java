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

public class UpdateSellerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("operation");
        HttpSession session = request.getSession();
        Seller oldUser = (Seller) session.getAttribute("activeSeller");
        SellerDao userDao = new SellerDao(ConnectionProvider.getConnection());
        System.out.println("Seller reqqqqqqqqqqqqqq commings");
        if (op.trim().equals("changeAddress")) {
            try {
                String userAddress = request.getParameter("user_address");
                String userCity = request.getParameter("city");
                String userPincode = request.getParameter("pincode");
                String userState = request.getParameter("state");

                Seller user = new Seller();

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
                session.setAttribute("activeSeller", user);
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

                Seller user = new Seller(userName, userEmail, userPhone, userGender, userAddress, userCity, userPincode,
                        userState);
                user.setUserId(oldUser.getUserId());
                user.setUserPassword(oldUser.getUserPassword());
                user.setDateTime(oldUser.getDateTime());

                userDao.updateUser(user);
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
            response.sendRedirect("display_seller.jsp");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // TODO Auto-generated method stub
        doPost(req, resp);
    }

}
