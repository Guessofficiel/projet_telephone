<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
            <!DOCTYPE html>
            <html lang="fr">

            <head>
                <meta charset="UTF-8">
                <title>${not empty article ? 'Modifier' : 'Ajouter'} un Article - BALDE TECH</title>
                <link rel="stylesheet" href="css/style.css">
                <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
                <script>
                    function toggleType() {
                        var type = document.getElementById("type").value;
                        var telFields = document.getElementById("telephoneFields");
                        if (type === "TELEPHONE") {
                            telFields.style.display = "block";
                        } else {
                            telFields.style.display = "none";
                        }
                    }
                </script>
            </head>

            <body onload="toggleType()">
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

                <div class="container">
                    <div class="card" style="padding: 2rem; max-width: 700px; margin: 0 auto;">
                        <h1>${not empty article ? 'Modifier' : 'Ajouter'} un Article</h1>
                        <form action="articles" method="POST" enctype="multipart/form-data" style="margin-top: 2rem;">
                            <input type="hidden" name="id" value="${article.id}">
                            <input type="hidden" name="currentImageUrl" value="${article.imageUrl}">

                            <div class="form-group">
                                <label>Type d'article</label>
                                <select name="type" id="type" onchange="toggleType()" required>
                                    <option value="TELEPHONE" ${article.type=='TELEPHONE' ? 'selected' : '' }>Téléphone
                                    </option>
                                    <option value="ACCESSOIRE" ${article.type=='ACCESSOIRE' ? 'selected' : '' }>
                                        Accessoire
                                    </option>
                                </select>
                            </div>

                            <div class="form-group">
                                <label>Nom de l'article</label>
                                <div class="input-icon-group">
                                    <i class="fas fa-tag"></i>
                                    <input type="text" name="nom" value="${article.nom}" required>
                                </div>
                            </div>

                            <div class="form-group">
                                <label>Description</label>
                                <textarea name="description" rows="3">${article.description}</textarea>
                            </div>

                            <div style="display: flex; gap: 1rem;">
                                <div class="form-group" style="flex: 1;">
                                    <label>Prix (FCFA)</label>
                                    <div class="input-icon-group">
                                        <i class="fas fa-coins"></i>
                                        <input type="number" step="0.01" name="prix" value="${article.prix}" required>
                                    </div>
                                </div>
                                <div class="form-group" style="flex: 1;">
                                    <label>Quantité en stock</label>
                                    <div class="input-icon-group">
                                        <i class="fas fa-layer-group"></i>
                                        <input type="number" name="quantite" value="${article.quantiteStock}" required>
                                    </div>
                                </div>
                            </div>

                            <div id="telephoneFields">
                                <div style="display: flex; gap: 1rem;">
                                    <div class="form-group" style="flex: 1;">
                                        <label>Marque</label>
                                        <div class="input-icon-group">
                                            <i class="fas fa-copyright"></i>
                                            <input type="text" name="marque" value="${article.marque}">
                                        </div>
                                    </div>
                                    <div class="form-group" style="flex: 1;">
                                        <label>Modèle</label>
                                        <div class="input-icon-group">
                                            <i class="fas fa-mobile"></i>
                                            <input type="text" name="modele" value="${article.modele}">
                                        </div>
                                    </div>
                                </div>
                                <div style="display: flex; gap: 1rem;">
                                    <div class="form-group" style="flex: 1;">
                                        <label>RAM</label>
                                        <div class="input-icon-group">
                                            <i class="fas fa-memory"></i>
                                            <input type="text" name="ram" value="${article.ram}">
                                        </div>
                                    </div>
                                    <div class="form-group" style="flex: 1;">
                                        <label>Stockage</label>
                                        <div class="input-icon-group">
                                            <i class="fas fa-hard-drive"></i>
                                            <input type="text" name="stockage" value="${article.stockage}">
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <div class="form-group">
                                <label>Image de l'article</label>
                                <input type="file" name="image" accept="image/*">
                                <c:set var="previewImg"
                                    value="${(not empty article.imageUrl and fn:trim(article.imageUrl) != '') ? article.imageUrl : 'images/default.png'}" />
                                <c:set var="finalPreview"
                                    value="${fn:contains(previewImg, '://') ? previewImg : pageContext.request.contextPath.concat('/').concat(previewImg)}" />
                                <div
                                    style="margin-top: 1rem; border: 1px dashed #ddd; padding: 1rem; border-radius: 8px; text-align: center;">
                                    <p style="font-size: 0.8rem; color: #666; margin-bottom: 0.5rem;">Aperçu actuel :
                                    </p>
                                    <img src="${finalPreview}" alt="Aperçu"
                                        style="max-width: 200px; max-height: 150px; border-radius: 4px; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
                                </div>
                            </div>

                            <div style="margin-top: 2rem;">
                                <button type="submit" class="btn btn-primary" style="width: 100%;">
                                    <i class="fas fa-save"></i> Enregistrer l'Article
                                </button>
                                <a href="articles?action=liste"
                                    style="display: block; text-align: center; margin-top: 1rem; color: #666;">
                                    <i class="fas fa-times"></i> Annuler
                                </a>
                            </div>
                        </form>
                    </div>
                </div>
            </body>

            </html>