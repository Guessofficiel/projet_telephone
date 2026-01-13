<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
            <!DOCTYPE html>
            <html lang="fr">

            <head>
                <meta charset="UTF-8">
                <title>Stock d'Articles - BALDE TECH</title>
                <link rel="stylesheet" href="css/style.css">
                <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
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

                <div class="container">
                    <div
                        style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 2rem;">
                        <h1>Catalogue d'Articles</h1>
                        <c:if test="${sessionScope.utilisateur != null and sessionScope.utilisateur.role == 'ADMIN'}">
                            <a href="articles?action=ajouter" class="btn btn-secondary"><i class="fas fa-plus"></i>
                                Nouvel Article</a>
                        </c:if>
                    </div>

                    <!-- Barre de recherche et filtres -->
                    <div
                        style="background: white; padding: 1.5rem; border-radius: 15px; box-shadow: 0 5px 15px rgba(0,0,0,0.05); margin-bottom: 2rem;">
                        <div style="display: flex; gap: 1rem; flex-wrap: wrap; align-items: center;">
                            <div style="flex: 1; min-width: 250px; position: relative;">
                                <i class="fas fa-search"
                                    style="position: absolute; left: 15px; top: 50%; transform: translateY(-50%); color: #b2bec3;"></i>
                                <input type="text" id="searchInput" placeholder="Rechercher un article..."
                                    style="width: 100%; padding: 0.8rem 0.8rem 0.8rem 2.5rem; border: 2px solid #dfe6e9; border-radius: 8px; font-size: 1rem; outline: none; transition: border-color 0.3s;"
                                    onfocus="this.style.borderColor = '#0044CC'"
                                    onblur="this.style.borderColor = '#dfe6e9'">
                            </div>
                            <div style="display: flex; gap: 0.5rem;">
                                <button onclick="filterArticles('ALL')" class="filter-btn active" data-filter="ALL"
                                    title="Tout voir">
                                    <i class="fas fa-layer-group"></i> Tout
                                </button>
                                <button onclick="filterArticles('TELEPHONE')" class="filter-btn" data-filter="TELEPHONE"
                                    title="Téléphones">
                                    <i class="fas fa-mobile-screen-button"></i> Téléphones
                                </button>
                                <button onclick="filterArticles('ACCESSOIRE')" class="filter-btn"
                                    data-filter="ACCESSOIRE" title="Accessoires">
                                    <i class="fas fa-headphones"></i> Accessoires
                                </button>
                            </div>
                        </div>
                    </div>

                    <style>
                        .filter-btn {
                            background: #f1f2f6;
                            border: none;
                            padding: 0.8rem 1.2rem;
                            border-radius: 8px;
                            cursor: pointer;
                            font-weight: 600;
                            color: #636e72;
                            transition: all 0.3s;
                            display: flex;
                            align-items: center;
                            gap: 0.5rem;
                        }

                        .filter-btn:hover {
                            background: #dfe6e9;
                        }

                        .filter-btn.active {
                            background: #0044CC;
                            color: white;
                        }
                    </style>

                    <script>
                        function filterArticles(type) {
                            // Update buttons styling
                            document.querySelectorAll('.filter-btn').forEach(btn => btn.classList.remove('active'));
                            // Fix: Use concatenation to avoid JSP EL conflict with ${type}
                            var selector = ".filter-btn[data-filter='" + type + "']";
                            document.querySelector(selector).classList.add('active');

                            applyFilters();
                        }

                        document.getElementById('searchInput').addEventListener('keyup', applyFilters);

                        function applyFilters() {
                            const searchVal = document.getElementById('searchInput').value.toLowerCase();
                            const activeType = document.querySelector('.filter-btn.active').getAttribute('data-filter');
                            const cards = document.querySelectorAll('.card-item');

                            cards.forEach(card => {
                                const cardType = card.getAttribute('data-type');
                                const cardSearch = card.getAttribute('data-search') || "";

                                const matchesType = (activeType === 'ALL' || cardType === activeType);
                                const matchesSearch = cardSearch.includes(searchVal);

                                if (matchesType && matchesSearch) {
                                    card.style.display = 'block';
                                } else {
                                    card.style.display = 'none';
                                }
                            });
                        }
                    </script>

                    <div class="card-grid"
                        style="display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 1.5rem;">
                        <c:forEach var="article" items="${articles}">
                            <div class="card card-item" data-type="${article.type}"
                                data-search="${fn:toLowerCase(article.nom)} ${fn:toLowerCase(article.description)}"
                                style="display: flex; flex-direction: column; height: 100%;">
                                <c:set var="rawImg"
                                    value="${not empty article.imageUrl and fn:trim(article.imageUrl) != '' ? article.imageUrl : 'images/default.png'}" />
                                <c:set var="finalImg"
                                    value="${fn:contains(rawImg, '://') ? rawImg : pageContext.request.contextPath.concat('/').concat(rawImg)}" />
                                <div
                                    style="height: 200px; width: 100%; display: flex; align-items: center; justify-content: center; overflow: hidden; background: #f8f9fa;">
                                    <img src="${finalImg}" alt="${article.nom}"
                                        style="max-height: 100%; max-width: 100%; object-fit: contain;">
                                </div>
                                <div class="card-content" style="flex: 1; display: flex; flex-direction: column;">
                                    <div class="card-title">${article.nom}</div>
                                    <p style="font-size: 0.9rem; color: #666; height: 40px; overflow: hidden;">
                                        ${article.description}</p>
                                    <div
                                        style="display:flex; justify-content: space-between; align-items: center; margin-top: auto; padding-top: 1rem;">
                                        <span class="card-price">${article.prix} FCFA</span>
                                        <span style="font-size: 0.8rem;">Stock: ${article.quantiteStock}</span>
                                    </div>
                                    <div style="margin-top: 1rem; display: flex; gap: 0.5rem; flex-wrap: wrap;">
                                        <a href="articles?action=details&id=${article.id}" class="btn btn-info"
                                            style="flex: 1; text-align: center; background-color: #0fb9b1; color: white;">
                                            <i class="fas fa-eye"></i> Détails
                                        </a>
                                        <c:choose>
                                            <c:when
                                                test="${sessionScope.utilisateur != null and sessionScope.utilisateur.role == 'ADMIN'}">
                                                <a href="articles?action=modifier&id=${article.id}"
                                                    class="btn btn-primary" style="flex: 1; text-align: center;"><i
                                                        class="fas fa-pen"></i> Modifier</a>
                                                <a href="articles?action=supprimer&id=${article.id}"
                                                    class="btn btn-danger"
                                                    onclick="return confirm('Supprimer cet article ?')"
                                                    title="Supprimer">
                                                    <i class="fas fa-trash"></i>
                                                </a>
                                            </c:when>
                                            <c:when
                                                test="${sessionScope.utilisateur != null and sessionScope.utilisateur.role == 'CLIENT'}">
                                                <a href="panier?action=ajouter&id=${article.id}" class="btn btn-warning"
                                                    style="flex: 1; text-align: center; background-color: #f39c12; color: white;">
                                                    <i class="fas fa-cart-plus"></i> Panier
                                                </a>
                                                <a href="commande?action=acheter&id=${article.id}"
                                                    class="btn btn-primary"
                                                    style="flex: 1; text-align: center; background-color: #2ecc71;">
                                                    <i class="fas fa-shopping-cart"></i> Acheter
                                                </a>
                                            </c:when>
                                            <c:otherwise>
                                                <!-- Guest users - redirect to login -->
                                                <a href="login.jsp" class="btn btn-primary"
                                                    style="flex: 1; text-align: center; background-color: #0044CC;">
                                                    <i class="fas fa-sign-in-alt"></i> Se connecter
                                                </a>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>

                    <c:if test="${totalPages > 1}">
                        <div class="pagination"
                            style="display: flex; justify-content: center; gap: 0.5rem; margin-top: 2rem; flex-wrap: wrap;">
                            <c:if test="${currentPage > 1}">
                                <a href="articles?action=liste&page=${currentPage - 1}" class="btn btn-secondary"
                                    style="padding: 0.5rem 1rem;">&laquo; Précédent</a>
                            </c:if>

                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <a href="articles?action=liste&page=${i}" class="btn"
                                    style="padding: 0.5rem 1rem; ${currentPage == i ? 'background-color: #0044CC; color: white;' : 'background-color: #f1f2f6; color: #2d3436;'}">
                                    ${i}
                                </a>
                            </c:forEach>

                            <c:if test="${currentPage < totalPages}">
                                <a href="articles?action=liste&page=${currentPage + 1}" class="btn btn-secondary"
                                    style="padding: 0.5rem 1rem;">Suivant &raquo;</a>
                            </c:if>
                        </div>
                    </c:if>
                </div>
            </body>

            </html>