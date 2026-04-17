package com.groupe.isi.ecommercemaven.controllers;

import com.groupe.isi.ecommercemaven.dto.ProduitsDto;
import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.services.ProduitsService;
import com.groupe.isi.ecommercemaven.services.interfaces.IProduitsService;
import org.slf4j.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="ProduitsServlet", urlPatterns ={ "/produits", "/produits/add", "/produits/edit", "/produits/delete"})
public class ProduitsController extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(ProduitsController.class);
    private IProduitsService produitsService;

    @Override
    public void init() throws ServletException {
        produitsService = new ProduitsService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Logic to retrieve products can be added here
         String path = request.getServletPath();
         if ("/produits".equals(path)) {
             List<ProduitsDto> produits = produitsService.getAllProduits();
             request.setAttribute("produits", produits);
             request.getRequestDispatcher("/WEB-INF/jsp/pages/produits.jsp").forward(request, response);
         }else if ("/produits/edit".equals(path)) {
             // Logic to handle product editing can be added here
             String ref = request.getParameter("ref");
             ProduitsDto produit = produitsService.findProduitsByRef(ref);
             List<ProduitsDto> produits = produitsService.getAllProduits();

             if(produit != null && produits.size() > 0) {
                 request.setAttribute("produit", produit);
                 request.setAttribute("produits", produits);

                 request.getRequestDispatcher("/WEB-INF/jsp/pages/produits.jsp").forward(request, response);
             }else{
                 logger.warn("Produits not found");
             }
         } else if ("/produits/delete".equals(path)) {
             String ref = request.getParameter("ref");
             ProduitsDto produitsDto = produitsService.findProduitsByRef(ref);
             if(produitsDto != null) {
                 try {
                     produitsService.deleteProduits(ref);
                     request.getSession().setAttribute("successMessage", "Produit supprimé avec succès");
                 } catch (Exception e) {
                     logger.error("Erreur lors de la suppression du produit: {}", e.getMessage());
                     request.getSession().setAttribute("errorMessage", "Impossible de supprimer ce produit car il est lié à des achats");
                 }
                 response.sendRedirect(request.getContextPath() + "/produits");
             }else{
                 logger.warn("Produit not found for deletion");
                 request.getSession().setAttribute("errorMessage", "Produit non trouvé");
                 response.sendRedirect(request.getContextPath() + "/produits");
             }
         } else {
             logger.warn("No handler found for path {}", path);
         }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Logic to handle product creation can be added here
        String path = request.getServletPath();

        if("/produits/add".equals(path)) {
            String name = request.getParameter("name");
            String stockStr = request.getParameter("stock");

            if(name == null || name.trim().isEmpty() || stockStr == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Name and stock are required");
                return;
            }

            double stock = Double.parseDouble(stockStr);
            if(stock <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Stock must be a positive number");
                return;
            }
            ProduitsDto produitsDto = new ProduitsDto();
            produitsDto.setRef("REF-" + System.currentTimeMillis());
            produitsDto.setName(name);
            produitsDto.setStock(stock);

            UsersDto user = (UsersDto) request.getSession().getAttribute("user");
            // System.out.println("USER ID SESSION = " + user.getId());
            produitsDto.setUser(user);

            produitsService.createProduits(produitsDto);
            request.getSession().setAttribute("successMessage", "Produit created successfully");
            response.sendRedirect(request.getContextPath() + "/produits");
        } else if("/produits/edit".equals(path)) {
            String ref = request.getParameter("originalRef");
            ProduitsDto produitsDto = produitsService.findProduitsByRef(ref);
            if(produitsDto != null) {
                produitsDto.setName(request.getParameter("name"));
                String stockStr = request.getParameter("stock");

                if(stockStr == null || stockStr.trim().isEmpty()) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Stock is required");
                    return;
                }
                double stock = Double.parseDouble(stockStr);
                if(stock <= 0) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Stock must be a positive number");
                }
                produitsDto.setStock(stock);
                UsersDto user = (UsersDto) request.getSession().getAttribute("user");
                produitsDto.setUser(user);
                produitsService.updateProduits(produitsDto);
                request.getSession().setAttribute("successMessage", "Produit updated successfully");
                response.sendRedirect(request.getContextPath() + "/produits");
            }else {
                logger.warn("Produit not found for update");
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Produit not found");
                return;
            }
        }else{
            logger.warn("No handler found for path {}", path);
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No handler found for path " + path);
        }
    }
}
