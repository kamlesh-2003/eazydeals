package com.eazydeals.servlets;

import com.eazydeals.dao.SellerDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.eazydeals.dao.OrderDao;
import com.eazydeals.dao.UserDao;
import com.eazydeals.dao.SellerDao;

import com.eazydeals.entities.Order;
import com.eazydeals.helper.ConnectionProvider;
import com.eazydeals.helper.MailMessenger;

public class SellerUpdateOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int oid = Integer.parseInt(request.getParameter("oid"));
        String status = request.getParameter("status");
        OrderDao orderDao = new OrderDao(ConnectionProvider.getConnection());
        orderDao.updateOrderStatus(oid, status);
        if (status.trim().equals("Shipped") || status.trim().equals("Out For Delivery")) {
            Order order = orderDao.getOrderById(oid);
            SellerDao userDao = new SellerDao(ConnectionProvider.getConnection());
            MailMessenger.orderShipped(userDao.getUserName(order.getUserId()), userDao.getUserEmail(order.getUserId()),
                    order.getOrderId(), order.getDate().toString());
        }
        System.out.println(" aata check kar");
        response.sendRedirect("seller_display_orders.jsp");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
