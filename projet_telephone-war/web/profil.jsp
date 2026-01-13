<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <meta charset="UTF-8">
            <title>Mon Profil - BALDE TECH</title>
            <link rel="stylesheet" href="css/style.css">
            <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        </head>

        <body class="login-body">
            <nav class="navbar">
                <div class="logo"><img src="images/logo.png" alt="Logo"
                        style="height: 40px; vertical-align: middle; margin-right: 10px;"> BALDE TECH</div>
                <div class="menu">
                    <a href="dashboard"><i class="fas fa-arrow-left"></i> Retour au tableau de bord</a>
                </div>
            </nav>

            <div class="login-container" style="max-width: 600px; margin-top: 2rem;">
                <div class="login-header">
                    <h2><i class="fas fa-user-edit"></i> Modifier mon profil</h2>
                    <p>Mettez à jour vos informations personnelles</p>
                </div>

                <c:if test="${not empty param.success}">
                    <div class="alert alert-success">
                        ${param.success}
                    </div>
                </c:if>

                <form action="profil" method="post">
                    <div class="form-group">
                        <label for="nomComplet"><i class="fas fa-user"></i> Nom Complet</label>
                        <input type="text" id="nomComplet" name="nomComplet" value="${user.nomComplet}" required>
                    </div>

                    <div class="form-group">
                        <label for="email"><i class="fas fa-envelope"></i> Email</label>
                        <input type="email" id="email" name="email" value="${user.email}" required>
                    </div>

                    <div class="form-group">
                        <label for="telephone"><i class="fas fa-phone"></i> Téléphone</label>
                        <input type="tel" id="telephone" name="telephone" value="${user.telephone}" required>
                    </div>

                    <div class="form-group">
                        <label for="adresse"><i class="fas fa-map-marker-alt"></i> Adresse</label>
                        <textarea id="adresse" name="adresse" rows="3" required
                            style="width: 100%; padding: 0.8rem; border: 1px solid #dfe6e9; border-radius: 5px;">${user.adresse}</textarea>
                    </div>

                    <div class="form-group"
                        style="margin-top: 1.5rem; padding-top: 1.5rem; border-top: 1px solid #eee;">
                        <label for="password"><i class="fas fa-lock"></i> Nouveau mot de passe (laisser vide pour ne pas
                            changer)</label>
                        <input type="password" id="password" name="password" placeholder="********">
                    </div>

                    <button type="submit" class="btn btn-primary" style="width: 100%;">
                        <i class="fas fa-save"></i> Enregistrer les modifications
                    </button>
                </form>
            </div>
        </body>

        </html>