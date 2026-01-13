<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html lang="fr">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Connexion | BALDE TECH</title>
        <link rel="stylesheet" href="css/style.css?v=2">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>

    <body class="login-body">
        <div class="login-container">
            <div class="login-card">
                <div class="login-header">
                    <img src="images/logo.png" alt="Logo" style="height: 60px; margin-bottom: 1rem;">
                    <h2>Connexion</h2>
                    <p>Accédez à votre compte BALDE TECH</p>
                </div>

                <% if (request.getAttribute("erreur") !=null) { %>
                    <div class="alert alert-danger"
                        style="background: rgba(231, 76, 60, 0.1); color: #e74c3c; border-left: 5px solid #e74c3c; padding: 10px; border-radius: 5px; margin-bottom: 1rem;">
                        <%= request.getAttribute("erreur") %>
                    </div>
                    <% } %>

                        <% if (request.getParameter("success") !=null) { %>
                            <div class="alert alert-success">
                                <%= request.getParameter("success") %>
                            </div>
                            <% } %>

                                <form action="login" method="POST">
                                    <div class="form-group">
                                        <label for="nom">Nom d'utilisateur</label>
                                        <div class="input-icon-group">
                                            <i class="fas fa-user"></i>
                                            <input type="text" id="nom" name="nom" required placeholder="Ex: TBalde">
                                        </div>
                                    </div>
                                    <div class="form-group">
                                        <label for="password">Mot de passe</label>
                                        <div class="input-icon-group">
                                            <i class="fas fa-lock"></i>
                                            <input type="password" id="password" name="password" required
                                                placeholder="admin123">
                                        </div>
                                    </div>
                                    <button type="submit" class="btn btn-primary"
                                        style="width: 100%; padding: 0.75rem; border-radius: 50px;">
                                        <i class="fas fa-sign-in-alt"></i> Se connecter
                                    </button>
                                </form>

                                <div class="login-footer">
                                    <p>Pas encore de compte ? <a href="inscription.jsp"
                                            style="color: #0044CC; font-weight: bold;">S'inscrire</a></p>
                                    <p style="margin-top: 10px;"><a href="index.jsp"
                                            style="color: #999; font-size: 0.8rem;">Retour à l'accueil</a></p>
                                </div>
            </div>
        </div>
    </body>

    </html>