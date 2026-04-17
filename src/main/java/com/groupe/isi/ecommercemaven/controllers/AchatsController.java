package com.groupe.isi.ecommercemaven.controllers;

import com.groupe.isi.ecommercemaven.dto.AchatsDto;
import com.groupe.isi.ecommercemaven.dto.ProduitsDto;
import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.services.*;
import com.groupe.isi.ecommercemaven.services.interfaces.*;
import org.slf4j.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@WebServlet(name="AchatsServlet", urlPatterns = {"/achats","/achats/add", "/achats/edit","/achats/delete"})
public class AchatsController extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(AchatsController.class);
    private IAchatsService achatsService;
    private IProduitsService produitsService;
    private IUsersService usersService;

    @Override
    public void init () throws ServletException {
        achatsService = new AchatsService();
        produitsService = new ProduitsService();
        usersService = new UsersService();
    }

     @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        if ("/achats".equals(path)) {
            List<AchatsDto> achats = achatsService.getAllAchats();
            List<ProduitsDto> produits = produitsService.getAllProduits();
            List<UsersDto> users = usersService.getAllUsers();

            request.setAttribute("achats", achats);
            request.setAttribute("produits", produits);
            request.setAttribute("users", users);

            request.getRequestDispatcher("/WEB-INF/jsp/pages/achats.jsp").forward(request, response);
        } else if ("/achats/edit".equals(path)) {
            Long id = Long.parseLong(request.getParameter("id"));
            AchatsDto achat = achatsService.findAchatsById(id);
            if (achat != null) {
                List<ProduitsDto> produits = produitsService.getAllProduits();
                List<UsersDto> users = usersService.getAllUsers();
                request.setAttribute("achat", achat);
                request.setAttribute("produits", produits);
                request.setAttribute("users", users);

                request.getRequestDispatcher("/WEB-INF/jsp/pages/achats.jsp").forward(request, response);
            } else {
                logger.warn("Achat not found for id {}", id);
                response.sendRedirect(request.getContextPath() + "/achats");
            }
        } else if ("/achats/delete".equals(path)) {
            Long id = Long.parseLong(request.getParameter("id"));
            AchatsDto achat = achatsService.findAchatsById(id);
            if (achat != null) {
                try {
                    achatsService.deleteAchats(id);
                    request.getSession().setAttribute("successMessage", "Achat supprimé avec succès");
                } catch (Exception e) {
                    logger.error("Erreur lors de la suppression de l'achat: {}", e.getMessage());
                    request.getSession().setAttribute("errorMessage", "Impossible de supprimer cet achat");
                }
                response.sendRedirect(request.getContextPath() + "/achats");
            } else {
                logger.warn("Achat not found for id {}", id);
                request.getSession().setAttribute("errorMessage", "Achat non trouvé");
                response.sendRedirect(request.getContextPath() + "/achats");
            }
        } else {
            logger.warn("Invalid path {}", path);
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid path");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        if("/achats/add".equals(path)) {
            String productId = request.getParameter("productId");
            String userIdStr = request.getParameter("userId");
            String quantityStr = request.getParameter("quantity");
            String datePStr = request.getParameter("dateP");

            if(productId == null || productId.trim().isEmpty() || userIdStr == null || userIdStr.trim().isEmpty() 
                || quantityStr == null || datePStr == null) {
                request.getSession().setAttribute("errorMessage", "Tous les champs sont requis");
                response.sendRedirect(request.getContextPath() + "/achats");
                return;
            }

            try {
                Long userId = Long.parseLong(userIdStr);
                int quantity = Integer.parseInt(quantityStr);

                if(quantity <= 0) {
                    request.getSession().setAttribute("errorMessage", "La quantité doit être positive");
                    response.sendRedirect(request.getContextPath() + "/achats");
                    return;
                }

                ProduitsDto produit = produitsService.findProduitsByRef(productId);
                UsersDto user = usersService.findUsersById(userId);

                if(produit == null || user == null) {
                    request.getSession().setAttribute("errorMessage", "Produit ou utilisateur non trouvé");
                    response.sendRedirect(request.getContextPath() + "/achats");
                    return;
                }

                AchatsDto achat = new AchatsDto();
                achat.setProduct(produit);
                achat.setUser(user);
                achat.setQuantity(quantity);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date dateAchat = sdf.parse(datePStr);
                achat.setDateP(dateAchat);

                achatsService.createAchats(achat);
                request.getSession().setAttribute("successMessage", "Achat ajouté avec succès");
            } catch (NumberFormatException e) {
                logger.error("Erreur de parsing: {}", e.getMessage());
                request.getSession().setAttribute("errorMessage", "Données invalides");
            } catch (Exception e) {
                logger.error("Erreur lors de l'ajout de l'achat: {}", e.getMessage());
                request.getSession().setAttribute("errorMessage", "Erreur lors de l'ajout");
            }
            response.sendRedirect(request.getContextPath() + "/achats");
        } else if ("/achats/edit".equals(path)) {
            String idStr = request.getParameter("id");
            String productId = request.getParameter("productId");
            String userIdStr = request.getParameter("userId");
            String quantityStr = request.getParameter("quantity");
            String datePStr = request.getParameter("dateP");

            try {
                Long id = Long.parseLong(idStr);
                AchatsDto achat = achatsService.findAchatsById(id);
                if (achat == null) {
                    request.getSession().setAttribute("errorMessage", "Achat non trouvé");
                    response.sendRedirect(request.getContextPath() + "/achats");
                    return;
                }

                Long userId = Long.parseLong(userIdStr);
                int quantity = Integer.parseInt(quantityStr);
                if (quantity <= 0) {
                    request.getSession().setAttribute("errorMessage", "La quantité doit être positive");
                    response.sendRedirect(request.getContextPath() + "/achats");
                    return;
                }

                ProduitsDto produit = produitsService.findProduitsByRef(productId);
                UsersDto user = usersService.findUsersById(userId);
                if (produit == null || user == null) {
                    request.getSession().setAttribute("errorMessage", "Produit ou utilisateur non trouvé");
                    response.sendRedirect(request.getContextPath() + "/achats");
                    return;
                }

                achat.setProduct(produit);
                achat.setUser(user);
                achat.setQuantity(quantity);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date dateAchat = sdf.parse(datePStr);
                achat.setDateP(dateAchat);

                achatsService.updateAchats(achat);
                request.getSession().setAttribute("successMessage", "Achat mis à jour avec succès");
            } catch (Exception e) {
                logger.error("Erreur lors de la mise à jour de l'achat: {}", e.getMessage());
                request.getSession().setAttribute("errorMessage", "Erreur lors de la mise à jour");
            }
            response.sendRedirect(request.getContextPath() + "/achats");
        } else if ("/achats/delete".equals(path)) {
            Long id = Long.parseLong(request.getParameter("id"));
            try {
                achatsService.deleteAchats(id);
                request.getSession().setAttribute("successMessage", "Achat supprimé avec succès");
            } catch (Exception e) {
                logger.error("Erreur lors de la suppression: {}", e.getMessage());
                request.getSession().setAttribute("errorMessage", "Impossible de supprimer");
            }
            response.sendRedirect(request.getContextPath() + "/achats");
        } else {
            logger.warn("Invalid path {}", path);
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid path");
        }
    }
}
