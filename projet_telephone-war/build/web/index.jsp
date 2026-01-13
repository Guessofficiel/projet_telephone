<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html lang="fr">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Bienvenue | BALDE TECH</title>
        <link rel="stylesheet" href="css/style.css">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <style>
            .hero {
                height: 100vh;
                display: flex;
                align-items: center;
                justify-content: center;
                background: linear-gradient(135deg, #003399 0%, #0055FF 100%);
                color: white;
                text-align: center;
                overflow: hidden;
                position: relative;
            }

            .hero-content {
                z-index: 10;
            }

            .hero h1 {
                font-size: 4rem;
                margin-bottom: 20px;
                font-weight: 600;
            }

            .hero p {
                font-size: 1.5rem;
                margin-bottom: 40px;
                opacity: 0.9;
            }

            .hero .btn {
                padding: 15px 40px;
                font-size: 1.2rem;
                border-radius: 50px;
                text-transform: uppercase;
                letter-spacing: 1px;
                transition: transform 0.3s ease, box-shadow 0.3s ease;
                text-decoration: none;
                display: inline-block;
                background-color: white;
                color: #0044CC;
                font-weight: bold;
            }

            .hero .btn:hover {
                transform: translateY(-5px);
                box-shadow: 0 10px 20px rgba(0, 0, 0, 0.2);
                background-color: #F4F6F7;
            }
        </style>
    </head>

    <body>
        <div class="hero">
            <div class="hero-content">
                <img src="images/logo.png" alt="Logo BALDE TECH"
                    style="max-width: 250px; margin-bottom: 2rem; drop-shadow: 0 10px 20px rgba(0,0,0,0.2);">
                <h1>Bienvenue sur BALDE TECH</h1>
                <p>Le futur de la téléphonie commence ici.</p>
                <a href="choix_role.jsp" class="btn"><i class="fas fa-rocket"></i> Commencer l'aventure</a>
            </div>
        </div>
    </body>

    </html>