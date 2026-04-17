<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page session="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Tableau de bord - Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: #f5f6fa;
            font-family: 'Segoe UI', Arial, sans-serif;
        }
        .sidebar {
            min-height: 100vh;
            background: #181824;
            color: #fff;
            padding: 0;
        }
        .sidebar .nav-link {
            color: #b0b0b0;
            font-weight: 500;
            border-radius: 8px;
            margin: 6px 0;
            transition: background 0.2s, color 0.2s;
        }
        .sidebar .nav-link.active, .sidebar .nav-link:hover {
            background: #a084ee;
            color: #fff;
        }
        .sidebar .sidebar-header {
            font-size: 1.5rem;
            font-weight: 700;
            padding: 32px 0 24px 0;
            text-align: center;
            letter-spacing: 1px;
        }
        .main-content {
            background: linear-gradient(135deg, #a084ee 60%, #f5f6fa 100%);
            min-height: 100vh;
            padding: 40px 32px;
        }
        .welcome-box {
            background: #fff;
            border-radius: 18px;
            box-shadow: 0 4px 24px rgba(0,0,0,0.07);
            padding: 32px 28px;
            margin-bottom: 32px;
        }
        .welcome-box h1 {
            font-size: 2.1rem;
            font-weight: 700;
            margin-bottom: 8px;
        }
        .welcome-box p {
            font-size: 1.1rem;
            color: #7a5fd6;
        }
        .dashboard-cards .card {
            border-radius: 14px;
            box-shadow: 0 2px 12px rgba(160,132,238,0.07);
            border: none;
            margin-bottom: 24px;
        }
        .dashboard-cards .card-title {
            color: #a084ee;
            font-weight: 600;
        }
        .dashboard-cards .card-text {
            font-size: 2rem;
            font-weight: 700;
        }
        @media (max-width: 900px) {
            .main-content {
                padding: 24px 8px;
            }
            .sidebar {
                min-height: auto;
            }
        }
    </style>
</head>
<body>
<div class="container-fluid g-0">
    <div class="row g-0">
        <!-- Sidebar -->
        <nav class="col-lg-2 col-md-3 sidebar d-flex flex-column p-3">
            <div class="sidebar-header mb-4">Ecommerce Admin</div>
            <ul class="nav flex-column mb-auto">
                <li class="nav-item">
                    <a class="nav-link active" href="#">Tableau de bord</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/produits">Produits</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/achats">Achats</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/ventes">Ventes</a>
                </li>
                <li class="nav-item mt-4">
                    <a class="nav-link" href="${pageContext.request.contextPath}/logout">Déconnexion</a>
                </li>
            </ul>
            <div class="mt-auto text-center small" style="color:#7a5fd6;">Connecté en tant que<br><strong>${sessionScope.user.email}</strong></div>
        </nav>
        <!-- Main Content -->
        <main class="col-lg-10 col-md-9 main-content">
            <div class="welcome-box mb-4">
                <h1>Bienvenue, <span style="color:#a084ee;">${sessionScope.user.email}</span></h1>
                <p>Voici votre tableau de bord administrateur. Gérez vos produits, achats et ventes facilement.</p>
            </div>
            <div class="row dashboard-cards">
                <div class="col-md-4">
                    <div class="card text-center">
                        <div class="card-body">
                            <div class="card-title">Produits</div>
                            <div class="card-text">128</div>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card text-center">
                        <div class="card-body">
                            <div class="card-title">Achats</div>
                            <div class="card-text">56</div>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card text-center">
                        <div class="card-body">
                            <div class="card-title">Ventes</div>
                            <div class="card-text">34</div>
                        </div>
                    </div>
                </div>
            </div>
            <!-- Ici vous pouvez ajouter d'autres widgets, graphiques, etc. -->
        </main>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
