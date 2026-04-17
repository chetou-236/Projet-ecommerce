<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Inscription</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', Arial, sans-serif;
            background: #f5f6fa;
        }
        .register-section {
            background: #181824;
            color: #fff;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
        }
        .register-box {
            width: 100%;
            max-width: 370px;
            padding: 32px 28px;
            border-radius: 16px;
            box-shadow: 0 4px 24px rgba(0,0,0,0.10);
            background: #181824;
        }
        .register-box h2 {
            margin-bottom: 24px;
            font-size: 2rem;
            font-weight: 600;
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
        .signin {
            margin-top: 24px;
            text-align: center;
            font-size: 0.97rem;
            color: #b0b0b0;
        }
        .signin a {
            color: #fff;
            background: #232336;
            padding: 6px 18px;
            border-radius: 4px;
            margin-left: 8px;
            text-decoration: none;
            transition: background 0.2s;
        }
        .signin a:hover {
            background: #a084ee;
            color: #fff;
        }
        .error-message {
            color: #ff6b6b;
            background: #2d1e1e;
            padding: 8px 12px;
            border-radius: 4px;
            margin-bottom: 16px;
            text-align: center;
        }
        .welcome-section {
            min-height: 100vh;
            background: linear-gradient(135deg, #a084ee 60%, #f5f6fa 100%);
            color: #fff;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
        }
        .welcome-section h1 {
            font-size: 2.5rem;
            font-weight: 700;
            margin-bottom: 12px;
        }
        .welcome-section p {
            font-size: 1.2rem;
            font-weight: 400;
            margin-bottom: 32px;
        }
        .welcome-illustration {
            width: 80%;
            max-width: 340px;
            margin-top: 24px;
        }
        @media (max-width: 900px) {
            .welcome-section {
                min-height: 260px;
                order: -1;
            }
        }
    </style>
</head>
<body>
<div class="container-fluid g-0">
    <div class="row g-0">
        <div class="col-lg-6 register-section d-flex">
            <div class="register-box mx-auto">
                <h2>Inscription</h2>
                <form action="${pageContext.request.contextPath}/register" method="post">
                    <div class="mb-3">
                        <label for="email" class="form-label">Adresse e-mail</label>
                        <input type="text" id="email" name="email" class="form-control" required />
                    </div>
                    <div class="mb-3">
                        <label for="password" class="form-label">Mot de passe</label>
                        <input type="password" id="password" name="password" class="form-control" required />
                    </div>
                    <div class="mb-3">
                        <label for="confirm_password" class="form-label">Confirmer le mot de passe</label>
                        <input type="password" id="confirm_password" name="confirm_password" class="form-control" required />
                    </div>
                    <c:if test="${not empty message}">
                        <div class="error-message">${message}</div>
                    </c:if>
                    <button type="submit" class="btn btn-primary w-100 mt-2">S'inscrire</button>
                </form>
                <div class="signin">
                    Déjà un compte&nbsp;?
                    <a href="login">Connexion</a>
                </div>
            </div>
        </div>
        <div class="col-lg-6 welcome-section d-flex flex-column justify-content-center align-items-center">
            <h1 class="text-center">Bienvenue<br>
            <h5 class="text-center">sur votre espace <strong>Admin</strong>.</h5>
            </h1>
            <p class="text-center">Inscrivez-vous pour accéder à votre compte et profiter de nos services e-commerce.</p>
            <!-- Illustration simplifiée -->
            <svg class="welcome-illustration" viewBox="0 0 340 200" fill="none" xmlns="http://www.w3.org/2000/svg">
                <rect x="30" y="60" width="220" height="100" rx="18" fill="#fff" fill-opacity="0.13"/>
                <rect x="60" y="90" width="160" height="40" rx="10" fill="#fff" fill-opacity="0.18"/>
                <circle cx="110" cy="110" r="18" fill="#fff" fill-opacity="0.18"/>
                <rect x="200" y="120" width="40" height="10" rx="5" fill="#fff" fill-opacity="0.18"/>
                <ellipse cx="170" cy="180" rx="60" ry="10" fill="#000" fill-opacity="0.08"/>
                <!-- Personnage stylisé -->
                <circle cx="90" cy="80" r="18" fill="#fff" fill-opacity="0.7"/>
                <rect x="80" y="98" width="20" height="32" rx="8" fill="#fff" fill-opacity="0.7"/>
                <rect x="85" y="130" width="10" height="20" rx="5" fill="#fff" fill-opacity="0.7"/>
            </svg>
        </div>
    </div>
</div>
<!-- Bootstrap JS (optionnel) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

