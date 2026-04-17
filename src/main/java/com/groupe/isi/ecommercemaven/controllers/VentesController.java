package com.groupe.isi.ecommercemaven.controllers;

import com.groupe.isi.ecommercemaven.dto.VentesDto;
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

@WebServlet(name="VentesServlet", urlPatterns = {"/ventes", "/ventes/add", "/ventes/edit", "/ventes/delete"})
public class VentesController extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(VentesController.class);
    private IVentesService ventesService;
    private IProduitsService produitsService;
    private IUsersService usersService;

    @Override
    public void init() throws ServletException {
        ventesService = new VentesService();
        produitsService = new ProduitsService();
        usersService = new UsersService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        if ("/ventes".equals(path)) {
            List<VentesDto> ventes = ventesService.getAllVentes();
            List<ProduitsDto> produits = produitsService.getAllProduits();
            List<UsersDto> users = usersService.getAllUsers();

            request.setAttribute("ventes", ventes);
            request.setAttribute("produits", produits);
            request.setAttribute("users", users);

            request.getRequestDispatcher("/WEB-INF/jsp/pages/ventes.jsp").forward(request, response);
        } else if ("/ventes/edit".equals(path)) {
            Long id = Long.parseLong(request.getParameter("id"));
            VentesDto vente = ventesService.findVentesById(id);
            if (vente != null) {
                List<ProduitsDto> produits = produitsService.getAllProduits();
                List<UsersDto> users = usersService.getAllUsers();
                request.setAttribute("vente", vente);
                request.setAttribute("produits", produits);
                request.setAttribute("users", users);
                request.getRequestDispatcher("/WEB-INF/jsp/pages/ventes.jsp").forward(request, response);
            } else {
                logger.warn("Vente not found for id {}", id);
                response.sendRedirect(request.getContextPath() + "/ventes");
            }
        } else if ("/ventes/delete".equals(path)) {
            Long id = Long.parseLong(request.getParameter("id"));
            VentesDto vente = ventesService.findVentesById(id);
            if (vente != null) {
                try {
                    ventesService.deleteVentes(id);
                    request.getSession().setAttribute("successMessage", "Vente supprimée avec succès");
                } catch (Exception e) {
                    logger.error("Erreur lors de la suppression de la vente: {}", e.getMessage());
                    request.getSession().setAttribute("errorMessage", "Impossible de supprimer cette vente");
                }
                response.sendRedirect(request.getContextPath() + "/ventes");
            } else {
                logger.warn("Vente not found for id {}", id);
                request.getSession().setAttribute("errorMessage", "Vente non trouvée");
                response.sendRedirect(request.getContextPath() + "/ventes");
            }
        } else {
            logger.warn("Invalid path {}", path);
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid path");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        if ("/ventes/add".equals(path)) {
            String productId = request.getParameter("productId");
            String userIdStr = request.getParameter("userId");
            String quantityStr = request.getParameter("quantity");
            String datePStr = request.getParameter("dateP");

            if (productId == null || productId.trim().isEmpty() || userIdStr == null || userIdStr.trim().isEmpty()
                    || quantityStr == null || datePStr == null) {
                request.getSession().setAttribute("errorMessage", "Tous les champs sont requis");
                response.sendRedirect(request.getContextPath() + "/ventes");
                return;
            }

            try {
                Long userId = Long.parseLong(userIdStr);
                int quantity = Integer.parseInt(quantityStr);

                if (quantity <= 0) {
                    request.getSession().setAttribute("errorMessage", "La quantité doit être positive");
                    response.sendRedirect(request.getContextPath() + "/ventes");
                    return;
                }

                ProduitsDto produit = produitsService.findProduitsByRef(productId);
                UsersDto user = usersService.findUsersById(userId);

                if (produit == null || user == null) {
                    request.getSession().setAttribute("errorMessage", "Produit ou utilisateur non trouvé");
                    response.sendRedirect(request.getContextPath() + "/ventes");
                    return;
                }

                VentesDto vente = new VentesDto();
                vente.setProduct(produit);
                vente.setUser(user);
                vente.setQuantity(quantity);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date dateVente = sdf.parse(datePStr);
                vente.setDateP(dateVente);

                ventesService.createVentes(vente);
                request.getSession().setAttribute("successMessage", "Vente ajoutée avec succès");
            } catch (NumberFormatException e) {
                logger.error("Erreur de parsing: {}", e.getMessage());
                request.getSession().setAttribute("errorMessage", "Données invalides");
            } catch (Exception e) {
                logger.error("Erreur lors de l'ajout de la vente: {}", e.getMessage());
                request.getSession().setAttribute("errorMessage", "Erreur lors de l'ajout");
            }
            response.sendRedirect(request.getContextPath() + "/ventes");
        } else if ("/ventes/edit".equals(path)) {
            String idStr = request.getParameter("id");
            String productId = request.getParameter("productId");
            String userIdStr = request.getParameter("userId");
            String quantityStr = request.getParameter("quantity");
            String datePStr = request.getParameter("dateP");

            try {
                Long id = Long.parseLong(idStr);
                VentesDto vente = ventesService.findVentesById(id);
                if (vente == null) {
                    request.getSession().setAttribute("errorMessage", "Vente non trouvée");
                    response.sendRedirect(request.getContextPath() + "/ventes");
                    return;
                }

                Long userId = Long.parseLong(userIdStr);
                int quantity = Integer.parseInt(quantityStr);
                if (quantity <= 0) {
                    request.getSession().setAttribute("errorMessage", "La quantité doit être positive");
                    response.sendRedirect(request.getContextPath() + "/ventes");
                    return;
                }

                ProduitsDto produit = produitsService.findProduitsByRef(productId);
                UsersDto user = usersService.findUsersById(userId);
                if (produit == null || user == null) {
                    request.getSession().setAttribute("errorMessage", "Produit ou utilisateur non trouvé");
                    response.sendRedirect(request.getContextPath() + "/ventes");
                    return;
                }

                vente.setProduct(produit);
                vente.setUser(user);
                vente.setQuantity(quantity);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date dateVente = sdf.parse(datePStr);
                vente.setDateP(dateVente);

                ventesService.updateVentes(vente);
                request.getSession().setAttribute("successMessage", "Vente mise à jour avec succès");
            } catch (Exception e) {
                logger.error("Erreur lors de la mise à jour de la vente: {}", e.getMessage());
                request.getSession().setAttribute("errorMessage", "Erreur lors de la mise à jour");
            }
            response.sendRedirect(request.getContextPath() + "/ventes");
        } else if ("/ventes/delete".equals(path)) {
            Long id = Long.parseLong(request.getParameter("id"));
            try {
                ventesService.deleteVentes(id);
                request.getSession().setAttribute("successMessage", "Vente supprimée avec succès");
            } catch (Exception e) {
                logger.error("Erreur lors de la suppression: {}", e.getMessage());
                request.getSession().setAttribute("errorMessage", "Impossible de supprimer");
            }
            response.sendRedirect(request.getContextPath() + "/ventes");
        } else {
            logger.warn("Invalid path {}", path);
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid path");
        }
    }
}
