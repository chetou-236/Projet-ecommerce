package com.groupe.isi.ecommercemaven.controllers;

import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.services.UsersService;
import com.groupe.isi.ecommercemaven.services.interfaces.IUsersService;
import org.slf4j.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet(name="RegisterServet", value = "/register")
public class RegisterController extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(RegisterController.class);
    private IUsersService usersService;

    @Override
    public void init() throws ServletException {
        usersService = new UsersService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.getRequestDispatcher("/WEB-INF/jsp/auth/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirm_password");

        // System.out.println("==== Inscription d'un Utilisateur ====");
        // System.out.println("DEBUG password=" + password + " confirm=" + confirmPassword);

        if(!password.equals(confirmPassword)){
            req.setAttribute("error", "Le mot de passe ne correspond pas!");
            req.getRequestDispatcher("/WEB-INF/jsp/auth/register.jsp").forward(req, resp);
            return;
        }


        try{
            UsersDto user = new UsersDto();
            user.setEmail(email.trim());
            user.setPassword(password);

            // System.out.println("Avant register service");
            boolean result = usersService.register(user);
            // System.out.println("Après register service : " + result);

            if(!result) {
                System.out.println("Erreur lors de l'inscription de l'utilisateur!");
                req.setAttribute("error", "Une erreur est survenue lors de l'inscription!");
                req.getRequestDispatcher("/WEB-INF/jsp/auth/register.jsp").forward(req, resp);
            }else{
                System.out.println("Inscription de l'utilisateur avec success!");
                resp.sendRedirect(req.getContextPath()+"/login");
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
