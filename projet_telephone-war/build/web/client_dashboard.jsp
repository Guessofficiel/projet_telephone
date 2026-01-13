<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Mon Espace - BALDE TECH</title>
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

                .order-card {
                    background: white;
                    padding: 1.5rem;
                    border-radius: 10px;
                    margin-bottom: 1rem;
                    box-shadow: 0 2px 5px rgba(0, 0, 0, 0.05);
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                }

                .btn-primary {
                    background: #0044CC;
                    color: white;
                    padding: 0.5rem 1rem;
                    border-radius: 5px;
                    text-decoration: none;
                }
            </style>
        </head>

        <body>
            <nav class="navbar">
                <div class="logo"><img src="images/logo.png" alt="Logo"
                        style="height: 40px; vertical-align: middle; margin-right: 10px;"> BALDE TECH</div>
                <div class="menu">
                    <a href="dashboard"><i class="fas fa-house"></i> Mon Espace</a>
                    <a href="articles?action=liste"><i class="fas fa-shopping-bag"></i> Boutique</a>
                    <a href="logout" style="color: #FF7675;"><i class="fas fa-right-from-bracket"></i> Déconnexion</a>
                </div>
            </nav>

            <div class="container" style="max-width: 1200px; margin: 2rem auto; padding: 0 1rem;">
                <div class="header">
                    <h1>Espace Client</h1>
                    <p>Bienvenue, ${utilisateur.nomComplet} (ID: ${utilisateur.id})</p>
                </div>

                <div
                    style="display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 1.5rem; margin-bottom: 2rem;">
                    <div
                        style="background: white; padding: 1.5rem; border-radius: 10px; text-align: center; box-shadow: 0 5px 15px rgba(0,0,0,0.05);">
                        <i class="fas fa-coins fa-2x" style="color: #0044CC; margin-bottom: 1rem;"></i>
                        <h3 style="margin: 0; font-size: 2rem; color: #2d3436;">${clientTotalDepense} FCFA</h3>
                        <p style="color: #636e72;">Total Dépensé</p>
                    </div>
                    <div
                        style="background: white; padding: 1.5rem; border-radius: 10px; text-align: center; box-shadow: 0 5px 15px rgba(0,0,0,0.05);">
                        <i class="fas fa-shopping-bag fa-2x" style="color: #0044CC; margin-bottom: 1rem;"></i>
                        <h3 style="margin: 0; font-size: 2rem; color: #2d3436;">${clientNbCommandes}</h3>
                        <p style="color: #636e72;">Commandes Effectuées</p>
                    </div>

                    <a href="profil" style="text-decoration: none;">
                        <div
                            style="background: white; padding: 1.5rem; border-radius: 10px; text-align: center; box-shadow: 0 5px 15px rgba(0,0,0,0.05); transition: transform 0.2s;">
                            <i class="fas fa-user-circle fa-2x" style="color: #0044CC; margin-bottom: 1rem;"></i>
                            <h3 style="margin: 0; font-size: 1.5rem; color: #2d3436;">Mon Profil</h3>
                            <p style="color: #636e72;">Modifier mes infos</p>
                        </div>
                    </a>

                    <a href="panier?action=voir" style="text-decoration: none;">
                        <div
                            style="background: white; padding: 1.5rem; border-radius: 10px; text-align: center; box-shadow: 0 5px 15px rgba(0,0,0,0.05); transition: transform 0.2s;">
                            <i class="fas fa-shopping-cart fa-2x" style="color: #0044CC; margin-bottom: 1rem;"></i>
                            <h3 style="margin: 0; font-size: 1.5rem; color: #2d3436;">Mon Panier</h3>
                            <p style="color: #636e72;">Voir mes articles</p>
                        </div>
                    </a>
                </div>

                <div class="card">
                    <h2><i class="fas fa-history"></i> Mes Commandes</h2>
                    <br>
                    <c:if test="${empty commandes}">
                        <p>Vous n'avez pas encore passé de commande.</p>
                        <br>
                        <a href="articles?action=liste" class="btn-primary">Commencer mes achats</a>
                    </c:if>

                    <c:forEach var="cmd" items="${commandes}">
                        <div class="order-card">
                            <div>
                                <h3>${cmd.nomArticle}</h3>
                                <p style="color: #636e72;">Date: ${cmd.dateCommande}</p>
                            </div>
                            <div>
                                <span style="font-weight: bold; font-size: 1.2rem;">${cmd.montantPaye} FCFA</span>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </div>
        </body>

        </html>