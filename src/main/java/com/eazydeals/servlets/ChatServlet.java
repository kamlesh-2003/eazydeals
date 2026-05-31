package com.eazydeals.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/ChatServlet")
public class ChatServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String msg = req.getParameter("msg").toLowerCase();
        String reply;

        if (msg.contains("hello") || msg.contains("hi")) {
            reply = "Hello! Welcome to EazyDeals 😊";
        } else if (msg.contains("order")) {
            reply = "You can track your order from the Orders section.";
        } else if (msg.contains("payment")) {
            reply = "We support UPI, Cards and Net Banking.";
        } else if (msg.contains("contact")) {
            reply = "You can contact support at support@eazydeals.com";
        } else {
            reply = "Sorry, I didn’t understand. Can you rephrase?";
        }

        resp.getWriter().print(reply);
    }
}
