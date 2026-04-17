<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des achats</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: #f5f6fa;
            font-family: 'Segoe UI', Arial, sans-serif;
        }
        .achat-section {
            min-height: 100vh;
            display: flex;
            align-items: stretch;
            justify-content: center;
            padding: 40px 32px;
            gap: 32px;
        }
        .form-box {
            background: #181824;
            color: #fff;
            border-radius: 16px;
            box-shadow: 0 4px 24px rgba(0,0,0,0.10);
            padding: 32px 28px;
            width: 100%;
            max-width: 370px;
            height: fit-content;
        }
        .form-box h2 {
            color: #a084ee;
            font-size: 1.5rem;
            font-weight: 600;
            margin-bottom: 24px;
        }
        .form-label {
            color: #fff;
        }
        .form-control {
            background: #232336;
            color: #fff;
            border: none;
            border-radius: 6px;
        }
        .form-control:focus {
            outline: none;
            box-shadow: 0 0 0 2px #a084ee44;
            border: none;
            background: #232336;
            color: #fff;
        }
        .btn-primary {
            background: #a084ee;
            border: none;
            font-weight: 600;
            transition: background 0.2s;
        }
        .btn-primary:hover {
            background: #7a5fd6;
        }
        .table-box {
            background: #fff;
            border-radius: 16px;
            box-shadow: 0 4px 24px rgba(160,132,238,0.07);
            padding: 24px 18px;
            width: 100%;
            display: flex;
            flex-direction: column;
            max-height: 600px;
        }
        .table-box h2 {
            flex-shrink: 0;
            margin-bottom: 16px;
        }
        .table-responsive {
            flex: 1;
            overflow-y: auto;
            border-radius: 8px;
        }
        .table thead {
            background: linear-gradient(90deg, #a084ee 60%, #f5f6fa 100%);
            color: #fff;
        }
        .table th, .table td {
            vertical-align: middle;
        }
        .action-btns .btn {
            margin-right: 6px;
        }
        @media (max-width: 1100px) {
            .achat-section {
                flex-direction: column;
                align-items: stretch;
            }
            .form-box {
                margin-right: 0;
                margin-bottom: 32px;
            }
        }
    </style>
</head>
<body>
<div class="container-fluid g-0">
    <div class="row g-0">
        <!-- Sidebar -->
        <nav class="col-lg-2 sidebar d-flex flex-column p-3" style="background:#181824;color:#fff;">
            <div class="sidebar-header mb-4" style="font-weight:700; text-align:center;">Ecommerce Admin</div>
            <ul class="nav flex-column mb-auto">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/dashboard" style="color:#b0b0b0">Tableau de bord</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/produits" style="color:#b0b0b0">Produits</a></li>
                <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/achats" style="color:#fff;background:#a084ee;">Achats</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/ventes" style="color:#b0b0b0">Ventes</a></li>
                <li class="nav-item mt-4"><a class="nav-link" href="${pageContext.request.contextPath}/logout" style="color:#b0b0b0">Déconnexion</a></li>
            </ul>
            <div class="mt-auto text-center small" style="color:#7a5fd6;">Connecté en tant que<br><strong>${sessionScope.user.email}</strong></div>
        </nav>

        <!-- Main content -->
        <main class="col-lg-10">
            <div class="container achat-section">
    <!-- Messages d'alerte -->
    <c:if test="${not empty sessionScope.successMessage}">
        <div class="alert alert-success alert-dismissible fade show position-fixed top-0 start-50 translate-middle-x mt-3" role="alert" style="z-index:1050;">
            ${sessionScope.successMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
        <% session.removeAttribute("successMessage"); %>
    </c:if>
    <c:if test="${not empty sessionScope.errorMessage}">
        <div class="alert alert-danger alert-dismissible fade show position-fixed top-0 start-50 translate-middle-x mt-3" role="alert" style="z-index:1050;">
            ${sessionScope.errorMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
        <% session.removeAttribute("errorMessage"); %>
    </c:if>

    <!-- Formulaire Ajout -->
    <div class="form-box">
        <h2>Ajouter un achat</h2>
        <form action="${pageContext.request.contextPath}/achats/${not empty achat ? 'edit' : 'add'}" method="post">
            <c:if test="${not empty achat}">
                <input type="hidden" name="id" value="${achat.id}" />
            </c:if>
            <div class="mb-3">
                <label for="productId" class="form-label">Produit</label>
                <select id="productId" name="productId" class="form-control" required>
                    <option value="">-- Sélectionner un produit --</option>
                    <c:forEach var="p" items="${produits}">
                        <option value="${p.ref}" <c:if test="${not empty achat and p.ref eq achat.product.ref}">selected</c:if>>${p.name} (${p.ref})</option>
                    </c:forEach>
                </select>
            </div>
            <div class="mb-3">
                <label for="userId" class="form-label">Utilisateur</label>
                <select id="userId" name="userId" class="form-control" required>
                    <option value="">-- Sélectionner un utilisateur --</option>
                    <c:forEach var="u" items="${users}">
                        <option value="${u.id}" <c:if test="${not empty achat and u.id eq achat.user.id}">selected</c:if>>${u.email}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="mb-3">
                <label for="quantity" class="form-label">Quantité</label>
                <input type="number" id="quantity" name="quantity" class="form-control" required min="1" value="${achat.quantity}" />
            </div>
            <div class="mb-3">
                <label for="dateP" class="form-label">Date</label>
                <input type="date" id="dateP" name="dateP" class="form-control" required value="${achat.dateP}" />
            </div>
            <button type="submit" class="btn btn-primary w-100 mt-2"><c:choose><c:when test="${not empty achat}">Mettre à jour</c:when><c:otherwise>Ajouter</c:otherwise></c:choose></button>
            <c:if test="${not empty achat}">
                <a href="${pageContext.request.contextPath}/achats" class="btn btn-secondary w-100 mt-2">Annuler</a>
            </c:if>
        </form>
    </div>

    <!-- Tableau des achats -->
    <div class="table-box flex-grow-1">
        <h2 class="mb-4" style="color:#a084ee;">Liste des achats</h2>
        <div class="table-responsive">
            <table class="table align-middle">
                <thead>
                    <tr>
                        <th>Produit</th>
                        <th>Quantité</th>
                        <th>Date</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                <c:if test="${empty achats}">
                    <tr>
                        <td colspan="4" class="text-center text-muted">Aucun achat enregistré</td>
                    </tr>
                </c:if>
                <c:forEach var="a" items="${achats}">
                    <tr>
                        <td>${a.product.name}</td>
                        <td>${a.quantity}</td>
                        <td>${a.dateP}</td>
                        <td class="action-btns">
                            <a href="${pageContext.request.contextPath}/achats/edit?id=${a.id}" class="btn btn-sm btn-outline-primary">Éditer</a>
                            <a href="${pageContext.request.contextPath}/achats/delete?id=${a.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Supprimer cet achat ?');">Supprimer</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
            </div> <!-- end .container achat-section -->
        </main>
    </div> <!-- end .row -->
</div> <!-- end .container-fluid -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

