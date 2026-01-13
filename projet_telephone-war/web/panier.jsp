<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Mon Panier - BALDE TECH</title>
            <link rel="stylesheet" href="css/style.css">
            <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
            <style>
                .cart-table {
                    width: 100%;
                    border-collapse: collapse;
                    margin-bottom: 2rem;
                    background: white;
                    border-radius: 10px;
                    overflow: hidden;
                    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);
                }

                .cart-table th,
                .cart-table td {
                    padding: 1rem;
                    text-align: left;
                    border-bottom: 1px solid #eee;
                }

                .cart-table th {
                    background-color: #f8f9fa;
                    font-weight: 600;
                    color: #2d3436;
                }

                .cart-total {
                    background: white;
                    padding: 1.5rem;
                    border-radius: 10px;
                    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);
                    text-align: right;
                    margin-bottom: 2rem;
                }

                .total-price {
                    font-size: 2rem;
                    font-weight: 700;
                    color: #0044CC;
                }
            </style>
        </head>

        <body>
            <nav class="navbar">
                <div class="logo"><img src="images/logo.png" alt="Logo"
                        style="height: 40px; vertical-align: middle; margin-right: 10px;"> BALDE TECH</div>
                <div class="menu">
                    <a href="articles?action=liste"><i class="fas fa-arrow-left"></i> Continuer les achats</a>
                    <a href="panier?action=voir" class="active"><i class="fas fa-shopping-cart"></i> Panier (${panier !=
                        null ? panier.size() : 0})</a>
                    <c:if test="${sessionScope.utilisateur != null}">
                        <a href="dashboard"><i class="fas fa-user"></i> Mon Espace</a>
                        <a href="logout" style="color: #FF7675;"><i class="fas fa-right-from-bracket"></i>
                            Déconnexion</a>
                    </c:if>
                </div>
            </nav>

            <div class="container" style="max-width: 1000px; margin-top: 2rem;">
                <h1><i class="fas fa-shopping-cart"></i> Votre Panier</h1>

                <c:choose>
                    <c:when test="${empty panier}">
                        <div class="alert alert-info" style="text-align: center; padding: 3rem;">
                            <i class="fas fa-shopping-basket fa-3x" style="margin-bottom: 1rem; color: #b2bec3;"></i>
                            <p>Votre panier est vide.</p>
                            <a href="articles?action=liste" class="btn btn-primary">Découvrir nos produits</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div style="overflow-x: auto;">
                            <table class="cart-table">
                                <thead>
                                    <tr>
                                        <th>Produit</th>
                                        <th>Prix</th>
                                        <th>Quantité</th>
                                        <th>Sous-total</th>
                                        <th>Action</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="item" items="${panier}">
                                        <tr>
                                            <td>
                                                <div style="display: flex; align-items: center; gap: 1rem;">
                                                    <c:if test="${not empty item.article.imageUrl}">
                                                        <img src="${item.article.imageUrl}" alt="${item.article.nom}"
                                                            style="width: 50px; height: 50px; object-fit: contain;">
                                                    </c:if>
                                                    <strong>${item.article.nom}</strong>
                                                </div>
                                            </td>
                                            <td>${item.article.prix} FCFA</td>
                                            <td>${item.quantite}</td>
                                            <td><strong>${item.totalPrix} FCFA</strong></td>
                                            <td>
                                                <a href="panier?action=supprimer&id=${item.article.id}"
                                                    class="btn btn-danger"
                                                    style="padding: 0.25rem 0.5rem; font-size: 0.9rem;">
                                                    <i class="fas fa-trash"></i>
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>

                        <div class="cart-total">
                            <p style="margin-bottom: 0.5rem; color: #636e72;">Total de votre commande</p>
                            <div class="total-price">${totalPanier} FCFA</div>
                            <div style="margin-top: 1.5rem; display: flex; justify-content: flex-end; gap: 1rem;">
                                <a href="panier?action=vider" class="btn btn-danger"
                                    onclick="return confirm('Vider le panier ?')">
                                    <i class="fas fa-trash-alt"></i> Vider le panier
                                </a>
                                <!-- Checkout button handles validation later -->
                                <c:choose>
                                    <c:when test="${sessionScope.utilisateur != null}">
                                        <a href="commande?action=validerPanier" class="btn btn-primary btn-lg"
                                            style="background-color: #27ae60;">
                                            <i class="fas fa-check-circle"></i> Valider la commande
                                        </a>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="login.jsp" class="btn btn-primary">Se connecter pour commander</a>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </body>

        </html>