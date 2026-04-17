<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des produits</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: #f5f6fa;
            font-family: 'Segoe UI', Arial, sans-serif;
        }
        .produit-section {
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
            .produit-section {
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
                <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/produits" style="color:#fff;background:#a084ee;">Produits</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/achats" style="color:#b0b0b0">Achats</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/ventes" style="color:#b0b0b0">Ventes</a></li>
                <li class="nav-item mt-4"><a class="nav-link" href="${pageContext.request.contextPath}/logout" style="color:#b0b0b0">Déconnexion</a></li>
            </ul>
            <div class="mt-auto text-center small" style="color:#7a5fd6;">Connecté en tant que<br><strong>${sessionScope.user.email}</strong></div>
        </nav>

        <main class="col-lg-10">
            <div class="container produit-section">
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
    <!-- Formulaire Ajout/Edition -->
    <div class="form-box">
        <h2><c:choose><c:when test="${not empty produit}">Éditer un produit</c:when><c:otherwise>Ajouter un produit</c:otherwise></c:choose></h2>
        <form action="${pageContext.request.contextPath}/produits/${not empty produit ? 'edit':'add'}" method="post">
            <c:if test="${not empty produit}">
                <div class="mb-3">
                    <label for="ref" class="form-label">Référence</label>
                    <input type="text" id="ref" class="form-control" value="${produit.ref}" disabled />
                    <input type="hidden" name="originalRef" value="${produit.ref}" />
                </div>
            </c:if>
            <div class="mb-3">
                <label for="name" class="form-label">Nom du produit</label>
                <input type="text" id="name" name="name" class="form-control" required value="${produit.name}" />
            </div>
            <div class="mb-3">
                <label for="stock" class="form-label">Stock</label>
                <input type="number" id="stock" name="stock" class="form-control" required min="0" value="${produit.stock}" />
            </div>
            <input type="hidden" name="edit" value="${not empty produit}" />
            <button type="submit" class="btn btn-primary w-100 mt-2">
                <c:choose><c:when test="${not empty produit}">Mettre à jour</c:when><c:otherwise>Ajouter</c:otherwise></c:choose>
            </button>
        </form>
    </div>
    <!-- Tableau des produits -->
    <div class="table-box flex-grow-1">
        <h2 class="mb-4" style="color:#a084ee;">Liste des produits</h2>
        <div class="table-responsive">
            <table class="table align-middle">
                <thead>
                    <tr>
                        <th>Référence</th>
                        <th>Nom</th>
                        <th>Stock</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                <c:forEach var="p" items="${produits}">
                    <tr>
                        <td>${p.ref}</td>
                        <td>${p.name}</td>
                        <td>${p.stock}</td>
                        <td class="action-btns">
                            <a href="produits/edit?ref=${p.ref}" class="btn btn-sm btn-outline-primary">Éditer</a>
                            <a href="${pageContext.request.contextPath}/produits/delete?ref=${p.ref}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Supprimer ce produit ?');">Supprimer</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
            </div> <!-- end .container produit-section -->
        </main>
    </div> <!-- end .row -->
</div> <!-- end .container-fluid -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
