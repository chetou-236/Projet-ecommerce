package com.groupe.isi.ecommercemaven.controllers;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet(name="LogoutServlet", value = "/logout")
public class LogoutController extends HttpServlet {
    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response)
            throws javax.servlet.ServletException, java.io.IOException {
        // Invalidate the session to log out the user
        request.getSession().invalidate();
        request.getSession().setAttribute("user", null);
        // Redirect to the login page after logout
        response.sendRedirect(request.getContextPath() + "/login");
    }
}
