<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html lang="fr">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Inscription | BALDE TECH</title>
        <link rel="stylesheet" href="css/style.css?v=2">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>

    <body class="login-body">
        <div class="login-container">
            <div class="login-card">
                <div class="login-header">
                    <img src="images/logo.png" alt="Logo" style="height: 60px; margin-bottom: 1rem;">
                    <h2>Créer un compte</h2>
                    <p>Rejoignez la communauté BALDE TECH</p>
                </div>

                <% if (request.getAttribute("error") !=null) { %>
                    <div class="alert alert-danger"
                        style="background: rgba(231, 76, 60, 0.1); color: #e74c3c; padding: 10px; border-radius: 5px; margin-bottom: 20px; border-left: 5px solid #e74c3c;">
                        <%= request.getAttribute("error") %>
                    </div>
                    <% } %>

                        <form action="RegisterServlet" method="POST">
                            <div class="form-group">
                                <label for="nom">Nom d'utilisateur</label>
                                <div class="input-icon-group">
                                    <i class="fas fa-at"></i>
                                    <input type="text" id="nom" name="nom" placeholder="Ex: TBalde" required>
                                </div>
                            </div>
                            <div class="form-group" style="display: flex; gap: 10px;">
                                <div style="flex: 1;">
                                    <label for="prenom">Prénom</label>
                                    <div class="input-icon-group">
                                        <i class="fas fa-user-tag"></i>
                                        <input type="text" id="prenom" name="prenom" placeholder="Ex: Thierno" required>
                                    </div>
                                </div>
                                <div style="flex: 1;">
                                    <label for="nomFamille">Nom</label>
                                    <div class="input-icon-group">
                                        <i class="fas fa-signature"></i>
                                        <input type="text" id="nomFamille" name="nomFamille" placeholder="Ex: BALDE"
                                            required>
                                    </div>
                                </div>
                            </div>
                            <!-- All registrations are now for Admin accounts -->
                            <div class="form-group">
                                <label for="password">Mot de passe</label>
                                <div class="input-icon-group">
                                    <i class="fas fa-lock"></i>
                                    <input type="password" id="password" name="password" placeholder="••••••••"
                                        required>
                                </div>
                            </div>
                            <div class="form-group">
                                <label for="confirmPassword">Confirmer le mot de passe</label>
                                <div class="input-icon-group">
                                    <i class="fas fa-shield-halved"></i>
                                    <input type="password" id="confirmPassword" name="confirmPassword"
                                        placeholder="••••••••" required>
                                </div>
                            </div>

                            <button type="submit" class="btn btn-primary btn-block"><i class="fas fa-user-plus"></i>
                                Créer mon compte</button>
                        </form>

                        <div class="login-footer">
                            <p>Vous avez déjà un compte ? <a href="login.jsp"
                                    style="color: #0044CC; font-weight: bold;">Se connecter</a></p>
                        </div>
            </div>
        </div>
    </body>

    </html>