<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Finaliser l'achat - BALDE TECH</title>
            <link rel="stylesheet" href="css/style.css">
            <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
            <style>
                .purchase-card {
                    background: white;
                    padding: 2rem;
                    border-radius: 15px;
                    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
                    max-width: 600px;
                    margin: 2rem auto;
                }

                .form-group {
                    margin-bottom: 1.5rem;
                }

                .form-group label {
                    display: block;
                    margin-bottom: 0.5rem;
                    color: #2d3436;
                    font-weight: 600;
                }

                .form-control {
                    width: 100%;
                    padding: 0.8rem;
                    border: 2px solid #dfe6e9;
                    border-radius: 8px;
                    font-size: 1rem;
                    transition: border-color 0.3s;
                }

                .form-control:focus {
                    border-color: #0984e3;
                    outline: none;
                }

                .error-message {
                    background-color: #ff7675;
                    color: white;
                    padding: 1rem;
                    border-radius: 8px;
                    margin-bottom: 1rem;
                    text-align: center;
                }
            </style>
        </head>

        <body>
            <nav class="navbar">
                <div class="logo"><img src="images/logo.png" alt="Logo"
                        style="height: 40px; vertical-align: middle; margin-right: 10px;"> BALDE TECH</div>
                <div class="menu">
                    <a href="dashboard"><i class="fas fa-house"></i> Mon Espace</a>
                    <a href="articles?action=liste"><i class="fas fa-arrow-left"></i> Annuler</a>
                </div>
            </nav>

            <div class="container">
                <div class="purchase-card">
                    <h2 style="text-align: center; margin-bottom: 2rem; color: #0984e3;"><i
                            class="fas fa-credit-card"></i> Paiement Sécurisé</h2>

                    <c:if test="${not empty error}">
                        <div class="error-message">
                            <i class="fas fa-exclamation-circle"></i> ${error}
                        </div>
                    </c:if>

                    <div style="background: #f1f2f6; padding: 1rem; border-radius: 10px; margin-bottom: 2rem;">
                        <h3 style="margin-top: 0;">${article.nom}</h3>
                        <p>${article.description}</p>
                        <div
                            style="display: flex; justify-content: space-between; align-items: center; margin-top: 1rem;">
                            <strong>Prix à payer :</strong>
                            <span style="font-size: 1.5rem; color: #2d3436;">${article.prix} FCFA</span>
                        </div>
                    </div>

                    <form action="commande" method="post">
                        <input type="hidden" name="action" value="acheter">
                        <!-- Wait, Servlet doPost doesnt check action param logic broadly, but lets keep specific logic if needed or just post to servlet -->
                        <!-- The servlet doPost logic is direct. Let's make sure hidden inputs match servlet expectation -->
                        <input type="hidden" name="articleId" value="${article.id}">

                        <div class="form-group">
                            <label for="montant">Saisissez le montant pour confirmer (${article.prix} FCFA) :</label>
                            <div style="position: relative;">
                                <i class="fas fa-coins"
                                    style="position: absolute; left: 15px; top: 13px; color: #b2bec3;"></i>
                                <input type="number" step="0.01" id="montant" name="montant" class="form-control"
                                    style="padding-left: 35px;" placeholder="Ex: ${article.prix}" required>
                            </div>
                            <small style="color: #636e72;">Pour des raisons de sécurité, veuillez confirmer le prix
                                exact.</small>
                        </div>

                        <button type="submit" class="btn btn-primary"
                            style="width: 100%; display: block; text-align: center; font-size: 1.1rem;">
                            <i class="fas fa-check-circle"></i> Valider le paiement
                        </button>
                    </form>
                </div>
            </div>
        </body>

        </html>