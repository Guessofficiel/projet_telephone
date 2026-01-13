<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Reçu de Commande - BALDE TECH</title>
            <link rel="stylesheet" href="css/style.css">
            <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
            <style>
                .receipt-card {
                    background: white;
                    padding: 3rem;
                    border-radius: 0;
                    max-width: 800px;
                    margin: 2rem auto;
                    border: 1px solid #dfe6e9;
                    box-shadow: 0 0 20px rgba(0, 0, 0, 0.05);
                }

                .receipt-header {
                    text-align: center;
                    border-bottom: 2px dashed #b2bec3;
                    padding-bottom: 2rem;
                    margin-bottom: 2rem;
                }

                .receipt-details {
                    margin-bottom: 2rem;
                }

                .detail-row {
                    display: flex;
                    justify-content: space-between;
                    margin-bottom: 1rem;
                    padding-bottom: 0.5rem;
                    border-bottom: 1px solid #f1f2f6;
                }

                .item-row {
                    display: flex;
                    justify-content: space-between;
                    margin-bottom: 0.5rem;
                    color: #636e72;
                }

                .total-row {
                    display: flex;
                    justify-content: space-between;
                    margin-top: 1rem;
                    padding-top: 1rem;
                    border-top: 2px solid #2d3436;
                    font-weight: bold;
                    font-size: 1.2rem;
                }

                .actions {
                    display: flex;
                    gap: 1rem;
                    justify-content: center;
                    margin-top: 3rem;
                }

                @media print {
                    body {
                        background: white;
                    }

                    .navbar,
                    .actions {
                        display: none;
                    }

                    .receipt-card {
                        box-shadow: none;
                        border: none;
                        margin: 0;
                        padding: 0;
                    }
                }
            </style>
        </head>

        <body>
            <nav class="navbar">
                <div class="logo"><img src="images/logo.png" alt="Logo"
                        style="height: 40px; vertical-align: middle; margin-right: 10px;"> BALDE TECH</div>
                <div class="menu">
                    <a href="dashboard"><i class="fas fa-house"></i> Mon Espace</a>
                </div>
            </nav>

            <div class="container">
                <div class="receipt-card" id="receipt">
                    <div class="receipt-header">
                        <h1 style="color: #2d3436; margin-bottom: 0.5rem;">REÇU DE COMMANDE</h1>
                        <p style="color: #636e72;">BALDE TECH Inc.</p>
                        <p>Date : ${dateDuJour}</p>
                    </div>

                    <div class="receipt-details">
                        <div class="detail-row">
                            <span>Client :</span>
                            <strong>${user.nomComplet} (${user.email})</strong>
                        </div>

                        <h3
                            style="margin-top: 2rem; margin-bottom: 1rem; font-size: 1.1rem; border-bottom: 1px solid #eee; padding-bottom: 0.5rem;">
                            Articles achetés</h3>

                        <c:forEach var="item" items="${panierValide}">
                            <div class="item-row">
                                <span>${item.quantite}x ${item.article.nom}</span>
                                <span>${item.totalPrix} FCFA</span>
                            </div>
                        </c:forEach>

                        <div class="total-row">
                            <span>TOTAL PAYÉ :</span>
                            <span>${totalGlobal} FCFA</span>
                        </div>
                    </div>

                    <div style="text-align: center; margin-top: 3rem; color: #636e72; font-size: 0.9rem;">
                        <p>Merci de votre confiance !</p>
                        <p>Conservez ce reçu pour votre garantie.</p>
                    </div>
                </div>

                <div class="actions">
                    <button onclick="window.print()" class="btn btn-primary">
                        <i class="fas fa-print"></i> Imprimer / Télécharger PDF
                    </button>
                    <a href="articles?action=liste" class="btn btn-secondary">
                        <i class="fas fa-arrow-right"></i> Retour à la boutique
                    </a>
                    <a href="dashboard" class="btn btn-secondary" style="background-color: #0044CC; color: white;">
                        <i class="fas fa-user-circle"></i> Retour au tableau de bord
                    </a>
                </div>
            </div>
        </body>

        </html>