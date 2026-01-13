<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Stock - BALDE TECH</title>
            <link rel="stylesheet" href="css/style.css">
            <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
            <style>
                .header {
                    background: linear-gradient(135deg, #003399, #0055FF);
                    padding: 3rem 2rem;
                    border-radius: 15px;
                    color: white;
                    margin-bottom: 2rem;
                    box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
                }

                .stats {
                    display: grid;
                    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
                    gap: 1.5rem;
                    margin-bottom: 2rem;
                }

                .stat-box {
                    background: white;
                    padding: 2rem;
                    border-radius: 15px;
                    text-align: center;
                    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);
                    transition: transform 0.3s;
                }

                .stat-box:hover {
                    transform: translateY(-5px);
                }

                .stat-box h3 {
                    font-size: 2.5rem;
                    color: #0044CC;
                    margin-bottom: 0.5rem;
                }

                .card {
                    background: white;
                    border-radius: 15px;
                    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);
                    padding: 2rem;
                }

                .btn {
                    padding: 0.8rem 1.5rem;
                    border-radius: 8px;
                    text-decoration: none;
                    font-weight: 600;
                    display: inline-block;
                    transition: all 0.3s;
                }

                .btn-primary {
                    background: #0044CC;
                    color: white;
                }

                .btn-secondary {
                    background: #2D3436;
                    color: white;
                }
            </style>
        </head>

        <body>
            <nav class="navbar">
                <div class="logo"><img src="images/logo.png" alt="Logo"
                        style="height: 40px; vertical-align: middle; margin-right: 10px;"> BALDE TECH</div>
                <div class="menu">
                    <a href="dashboard"><i class="fas fa-house"></i> Tableau de bord</a>
                    <a href="articles?action=liste"><i class="fas fa-box"></i> Articles</a>
                    <a href="logout" style="color: #FF7675;"><i class="fas fa-right-from-bracket"></i> Déconnexion</a>
                </div>
            </nav>

            <div class="container" style="max-width: 1200px; margin: 2rem auto; padding: 0 1rem;">
                <div class="header">
                    <h1>Espace Administrateur</h1>
                    <p>Ravi de vous revoir, ${utilisateur.nomComplet}</p>
                </div>

                <div class="stats">
                    <div class="stat-box">
                        <i class="fas fa-shopping-cart fa-2x" style="color: #0044CC; margin-bottom: 1rem;"></i>
                        <h3>${nbCommandes}</h3>
                        <p>Commandes Passées</p>
                    </div>
                    <div class="stat-box">
                        <i class="fas fa-mobile-screen-button fa-2x" style="color: #0044CC; margin-bottom: 1rem;"></i>
                        <h3>${nbTelephones}</h3>
                        <p>Unités de Téléphones</p>
                    </div>
                    <div class="stat-box">
                        <i class="fas fa-headphones fa-2x" style="color: #0044CC; margin-bottom: 1rem;"></i>
                        <h3>${nbAccessoires}</h3>
                        <p>Unités d'Accessoires</p>
                    </div>
                </div>

                <div class="card">
                    <h2>Gestion de l'Inventaire</h2>
                    <p style="color: #636e72; margin-bottom: 1.5rem;">Gérez votre catalogue de smartphones et
                        accessoires ici.</p>
                    <div style="display: flex; gap: 1rem;">
                        <a href="articles?action=ajouter" class="btn btn-primary"><i class="fas fa-plus"></i> Nouvel
                            Article</a>
                        <a href="articles?action=liste" class="btn btn-secondary"><i class="fas fa-warehouse"></i> Voir
                            le Stock</a>
                    </div>
                </div>
            </div>
        </body>

        </html>