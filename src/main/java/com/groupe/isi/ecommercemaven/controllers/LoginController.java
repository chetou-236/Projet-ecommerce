package com.groupe.isi.ecommercemaven.controllers;

import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.services.UsersService;
import com.groupe.isi.ecommercemaven.services.interfaces.IUsersService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@WebServlet(name="LoginServet", value = "/login")
public class LoginController extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(LoginController.class);
    private IUsersService usersService;

    @Override
    public void init() throws ServletException {
        usersService = new UsersService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        if(req.getParameter("auth") != null){
            if(req.getParameter("auth").equals("no")){
                req.setAttribute("message", "Email ou Password incorrect.");
            }
        }

        req.getRequestDispatcher("/WEB-INF/jsp/auth/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try{
            UsersDto user = usersService.login(email, password);
            if(user != null){
                req.getSession().setAttribute("user", user);
                resp.sendRedirect(req.getContextPath() + "/dashboard");
                System.out.println("Connexion reussi avec l'utilisateur.");
            }else{
                resp.sendRedirect(req.getContextPath() + "/login?auth=no");
                System.out.println("Echec de la connexion : utilisateur non trouvé.");
            }
        }catch(Exception e){
            logger.error("Erreur lors de la tentative de connexion: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
