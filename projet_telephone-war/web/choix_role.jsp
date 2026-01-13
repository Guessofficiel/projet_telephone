<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html lang="fr">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Choisir votre profil | BALDE TECH</title>
        <link rel="stylesheet" href="css/style.css?v=2">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <style>
            .role-container {
                display: flex;
                gap: 2rem;
                justify-content: center;
                margin-top: 2rem;
                flex-wrap: wrap;
            }

            .role-card {
                background: white;
                padding: 2rem;
                border-radius: 15px;
                text-align: center;
                width: 200px;
                cursor: pointer;
                transition: transform 0.3s, box-shadow 0.3s;
                text-decoration: none;
                color: var(--dark-color);
                box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
            }

            .role-card:hover {
                transform: translateY(-10px);
                box-shadow: 0 15px 30px rgba(0, 0, 0, 0.2);
            }

            .role-icon {
                font-size: 3rem;
                color: var(--primary-color);
                margin-bottom: 1rem;
            }

            .role-title {
                font-size: 1.2rem;
                font-weight: 600;
            }
        </style>
    </head>

    <body class="login-body">
        <div class="login-container" style="flex-direction: column;">
            <div style="text-align: center; color: white; margin-bottom: 2rem;">
                <img src="images/logo.png" alt="Logo"
                    style="height: 80px; margin-bottom: 1rem; drop-shadow: 0 5px 15px rgba(0,0,0,0.2);">
                <h1 style="font-size: 2.5rem; font-weight: 600;">Bienvenue</h1>
                <p style="font-size: 1.2rem; opacity: 0.9;">Veuillez sélectionner votre profil</p>
            </div>

            <div class="role-container">
                <a href="inscription.jsp" class="role-card">
                    <i class="fas fa-user role-icon"></i>
                    <div class="role-title">Client</div>
                    <p style="font-size: 0.9rem; color: #7f8c8d; margin-top: 0.5rem;">Je souhaite faire des achats</p>
                </a>

                <a href="login.jsp" class="role-card">
                    <i class="fas fa-user-shield role-icon"></i>
                    <div class="role-title">Administrateur</div>
                    <p style="font-size: 0.9rem; color: #7f8c8d; margin-top: 0.5rem;">Gestion de la boutique</p>
                </a>
            </div>

            <div style="margin-top: 3rem;">
                <a href="index.jsp"
                    style="color: white; text-decoration: none; display: flex; align-items: center; opacity: 0.8; transition: opacity 0.3s;">
                    <i class="fas fa-arrow-left"></i> Retour à l'accueil
                </a>
            </div>
        </div>
    </body>

    </html>