package com.groupe.isi.ecommercemaven.controllers;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet(name="DashboardServlet", value = "/dashboard")
public class DashboardController extends HttpServlet {
    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response)
            throws javax.servlet.ServletException, java.io.IOException {
        // Logic to retrieve data for the dashboard can be added here
        request.getRequestDispatcher("/WEB-INF/jsp/pages/dashboard.jsp").forward(request, response);
    }
}
