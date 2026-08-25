<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${titre}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-4">
        <div class="row">
            <div class="col-md-12">
                <div class="card">
                    <div class="card-header bg-info text-white d-flex justify-content-between align-items-center">
                        <h1 class="card-title mb-0">
                            <i class="fas fa-list"></i> ${titre}
                        </h1>
                        <a href="<c:url value='/' />" class="btn btn-light">
                            <i class="fas fa-home"></i> Accueil
                        </a>
                    </div>
                    <div class="card-body">
                        <!-- Messages de notification -->
                        <c:if test="${not empty success}">
                            <div class="alert alert-success alert-dismissible fade show" role="alert">
                                ${success}
                                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                            </div>
                        </c:if>
                        <c:if test="${not empty error}">
                            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                                ${error}
                                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                            </div>
                        </c:if>
                        
                        <!-- Bouton de création -->
                        <div class="mb-3">
                            <a href="<c:url value='/ressources/create' />" class="btn btn-success">
                                <i class="fas fa-plus"></i> Nouvelle Ressource
                            </a>
                        </div>
                        
                        <!-- Tableau des ressources -->
                        <c:choose>
                            <c:when test="${not empty ressources}">
                                <div class="table-responsive">
                                    <table class="table table-striped table-hover">
                                        <thead class="table-dark">
                                            <tr>
                                                <th>ID</th>
                                                <th>Nom</th>
                                                <th>Nature</th>
                                                <th>État</th>
                                                <th>Actions</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="ressource" items="${ressources}">
                                                <tr>
                                                    <td><code>${ressource.id}</code></td>
                                                    <td>${ressource.nom}</td>
                                                    <td>${ressource.nature}</td>
                                                    <td>
                                                        <c:choose>
                                                            <c:when test="${ressource.etat}">
                                                                <span class="badge bg-success">Actif</span>
                                                            </c:when>
                                                            <c:otherwise>
                                                                <span class="badge bg-danger">Inactif</span>
                                                            </c:otherwise>
                                                        </c:choose>
                                                    </td>
                                                    <td>
                                                        <div class="btn-group" role="group">
                                                            <a href="<c:url value='/ressources/edit/${ressource.id}' />" 
                                                               class="btn btn-sm btn-warning">
                                                                <i class="fas fa-edit"></i>
                                                            </a>
                                                            <form method="post" 
                                                                  action="<c:url value='/ressources/toggle/${ressource.id}' />" 
                                                                  class="d-inline">
                                                                <button type="submit" class="btn btn-sm btn-info">
                                                                    <i class="fas fa-toggle-on"></i>
                                                                </button>
                                                            </form>
                                                            <form method="post" 
                                                                  action="<c:url value='/ressources/delete/${ressource.id}' />" 
                                                                  class="d-inline"
                                                                  onsubmit="return confirm('Êtes-vous sûr de vouloir supprimer cette ressource ?');">
                                                                <button type="submit" class="btn btn-sm btn-danger">
                                                                    <i class="fas fa-trash"></i>
                                                                </button>
                                                            </form>
                                                        </div>
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <div class="alert alert-info text-center">
                                    <h4><i class="fas fa-info-circle"></i> Aucune ressource trouvée</h4>
                                    <p>Cliquez sur "Nouvelle Ressource" pour commencer.</p>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://kit.fontawesome.com/a076d05399.js"></script>
</body>
</html>