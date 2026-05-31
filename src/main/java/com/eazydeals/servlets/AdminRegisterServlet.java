package com.eazydeals.servlets;

import java.io.IOException;

import com.eazydeals.dao.AdminDao;
import com.eazydeals.entities.Admin;
import com.eazydeals.helper.ConnectionProvider;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminRegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String gender = request.getParameter("gender");
        String address = request.getParameter("address");

        System.out.println(gender + "gendeeeeeerrrrrrrrrrrr");
        System.out.println(address + "   adddddddddd");

        Admin admin = new Admin(name, email, phone, password,gender,address);

        AdminDao dao = new AdminDao(ConnectionProvider.getConnection());

        boolean flag = dao.rsaveAdmin(admin);

        if (flag) {

            request.getSession().setAttribute("msg",
                    "Admin Registration Successful");

            response.sendRedirect("admin_panel.jsp");

        } else {

            request.getSession().setAttribute("msg",
                    "Registration Failed");

            response.sendRedirect("admin_panel.jsp");
        }
    }
}