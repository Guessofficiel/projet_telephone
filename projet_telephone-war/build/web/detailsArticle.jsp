<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
            <!DOCTYPE html>
            <html lang="fr">

            <head>
                <meta charset="UTF-8">
                <title>Détails de l'article - BALDE TECH</title>
                <link rel="stylesheet" href="css/style.css">
                <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
                <style>
                    .details-container {
                        background: white;
                        border-radius: 15px;
                        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
                        overflow: hidden;
                        display: flex;
                        flex-wrap: wrap;
                        margin-bottom: 2rem;
                    }

                    .product-image {
                        flex: 1;
                        min-width: 300px;
                        background: #f8f9fa;
                        display: flex;
                        align-items: center;
                        justify-content: center;
                        padding: 2rem;
                    }

                    .product-image img {
                        max-width: 100%;
                        max-height: 400px;
                        object-fit: contain;
                        transition: transform 0.3s;
                    }

                    .product-image img:hover {
                        transform: scale(1.05);
                    }

                    .product-info {
                        flex: 1;
                        min-width: 300px;
                        padding: 3rem;
                        display: flex;
                        flex-direction: column;
                    }

                    .product-title {
                        font-size: 2.5rem;
                        color: #2d3436;
                        margin-bottom: 0.5rem;
                        font-weight: 700;
                    }

                    .product-price {
                        font-size: 2rem;
                        color: #0044CC;
                        margin-bottom: 1.5rem;
                        font-weight: 600;
                    }

                    .badge {
                        display: inline-block;
                        padding: 0.25rem 0.75rem;
                        border-radius: 50px;
                        font-size: 0.85rem;
                        font-weight: 600;
                        background: #dfe6e9;
                        color: #636e72;
                        margin-bottom: 1rem;
                    }

                    .badge-stock {
                        background: #e1f7d5;
                        color: #26de81;
                    }

                    .specs-grid {
                        display: grid;
                        grid-template-columns: repeat(2, 1fr);
                        gap: 1rem;
                        margin: 2rem 0;
                        background: #f1f2f6;
                        padding: 1.5rem;
                        border-radius: 10px;
                    }

                    .spec-item {
                        margin-bottom: 0.5rem;
                    }

                    .spec-label {
                        display: block;
                        font-size: 0.85rem;
                        color: #636e72;
                        margin-bottom: 0.2rem;
                    }

                    .spec-value {
                        font-weight: 600;
                        color: #2d3436;
                        font-size: 1.1rem;
                    }

                    .actions {
                        margin-top: auto;
                        display: flex;
                        gap: 1rem;
                    }

                    .btn-lg {
                        padding: 1rem 2rem;
                        font-size: 1.1rem;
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
                        <a href="logout" style="color: #FF7675;"><i class="fas fa-right-from-bracket"></i>
                            Déconnexion</a>
                    </div>
                </nav>

                <div class="container" style="max-width: 1100px;">
                    <div style="margin-bottom: 1rem;">
                        <a href="articles?action=liste" style="color: #636e72; text-decoration: none;"><i
                                class="fas fa-arrow-left"></i> Retour au catalogue</a>
                    </div>

                    <div class="details-container">
                        <c:set var="rawImg"
                            value="${not empty article.imageUrl and fn:trim(article.imageUrl) != '' ? article.imageUrl : 'images/default.png'}" />
                        <c:set var="finalImg"
                            value="${fn:contains(rawImg, '://') ? rawImg : pageContext.request.contextPath.concat('/').concat(rawImg)}" />

                        <div class="product-image">
                            <img src="${finalImg}" alt="${article.nom}">
                        </div>

                        <div class="product-info">
                            <div style="display: flex; align-items: center; gap: 1rem;">
                                <span class="badge ${article.type == 'TELEPHONE' ? 'badge-primary' : 'badge-secondary'}"
                                    style="background: #74b9ff; color: white;">
                                    <i
                                        class="fas ${article.type == 'TELEPHONE' ? 'fa-mobile-screen-button' : 'fa-headphones'}"></i>
                                    ${article.type}
                                </span>
                                <span class="badge badge-stock"><i class="fas fa-check-circle"></i> En stock :
                                    ${article.quantiteStock}</span>
                            </div>

                            <h1 class="product-title">${article.nom}</h1>
                            <div class="product-price">${article.prix} FCFA</div>

                            <p style="color: #636e72; line-height: 1.6; font-size: 1.1rem;">
                                ${article.description}
                            </p>

                            <c:if test="${article.type == 'TELEPHONE'}">
                                <div class="specs-grid">
                                    <div class="spec-item">
                                        <span class="spec-label"><i class="fas fa-copyright"></i> Marque</span>
                                        <span class="spec-value">${article.marque}</span>
                                    </div>
                                    <div class="spec-item">
                                        <span class="spec-label"><i class="fas fa-mobile"></i> Modèle</span>
                                        <span class="spec-value">${article.modele}</span>
                                    </div>
                                    <div class="spec-item">
                                        <span class="spec-label"><i class="fas fa-memory"></i> RAM</span>
                                        <span class="spec-value">${article.ram}</span>
                                    </div>
                                    <div class="spec-item">
                                        <span class="spec-label"><i class="fas fa-hard-drive"></i> Stockage</span>
                                        <span class="spec-value">${article.stockage}</span>
                                    </div>
                                </div>
                            </c:if>

                            <div class="actions">
                                <c:choose>
                                    <c:when
                                        test="${sessionScope.utilisateur != null and sessionScope.utilisateur.role == 'CLIENT'}">
                                        <a href="panier?action=ajouter&id=${article.id}" class="btn btn-warning btn-lg"
                                            style="flex: 1; text-align: center; background-color: #f39c12; color: white;">
                                            <i class="fas fa-cart-plus"></i> Ajouter au panier
                                        </a>
                                        <a href="commande?action=acheter&id=${article.id}"
                                            class="btn btn-primary btn-lg"
                                            style="flex: 1; text-align: center; background-color: #2ecc71;">
                                            <i class="fas fa-shopping-cart"></i> Acheter maintenant
                                        </a>
                                    </c:when>
                                    <c:when
                                        test="${sessionScope.utilisateur != null and sessionScope.utilisateur.role == 'ADMIN'}">
                                        <a href="articles?action=modifier&id=${article.id}"
                                            class="btn btn-primary btn-lg" style="flex: 1; text-align: center;">
                                            <i class="fas fa-pen"></i> Modifier l'article
                                        </a>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="login.jsp" class="btn btn-secondary btn-lg"
                                            style="flex: 1; text-align: center;">
                                            <i class="fas fa-sign-in-alt"></i> Se connecter pour acheter
                                        </a>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </div>
                </div>
            </body>

            </html>