<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.2.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <div class="row mb-4">
            <div class="col">
                <h1><i class="fas fa-list"></i> ${pageTitle}</h1>
                <c:if test="${not empty filterInfo}">
                    <p class="text-muted"><i class="fas fa-filter"></i> ${filterInfo}</p>
                </c:if>
            </div>
            <div class="col text-end">
                <a href="${pageContext.request.contextPath}/ressources/new" class="btn btn-primary">
                    <i class="fas fa-plus"></i> Nouvelle Ressource
                </a>
            </div>
        </div>

        <!-- Messages de succès ou d'erreur -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle"></i> ${successMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle"></i> ${errorMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <!-- Filtres -->
        <div class="card mb-4">
            <div class="card-body">
                <h5 class="card-title"><i class="fas fa-filter"></i> Filtres</h5>
                <div class="row">
                    <div class="col-md-4">
                        <a href="${pageContext.request.contextPath}/ressources" class="btn btn-outline-secondary btn-sm">
                            <i class="fas fa-list"></i> Toutes
                        </a>
                    </div>
                    <div class="col-md-4">
                        <a href="${pageContext.request.contextPath}/ressources/etat/true" class="btn btn-outline-success btn-sm">
                            <i class="fas fa-check"></i> Disponibles
                        </a>
                        <a href="${pageContext.request.contextPath}/ressources/etat/false" class="btn btn-outline-warning btn-sm">
                            <i class="fas fa-times"></i> Non disponibles
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Table des ressources -->
        <div class="card">
            <div class="card-body">
                <c:choose>
                    <c:when test="${empty ressources}">
                        <div class="alert alert-info">
                            <i class="fas fa-info-circle"></i> Aucune ressource trouvée.
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="table-responsive">
                            <table class="table table-striped table-hover">
                                <thead class="table-dark">
                                    <tr>
                                        <th>ID</th>
                                        <th>Nom</th>
                                        <th>Nature</th>
                                        <th>État</th>
                                        <th class="text-center">Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="ressource" items="${ressources}">
                                        <tr>
                                            <td><strong>${ressource.id}</strong></td>
                                            <td>${ressource.nom}</td>
                                            <td>
                                                <span class="badge bg-info">${ressource.nature}</span>
                                            </td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${ressource.etat}">
                                                        <span class="badge bg-success">
                                                            <i class="fas fa-check"></i> Disponible
                                                        </span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-warning">
                                                            <i class="fas fa-times"></i> Non disponible
                                                        </span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td class="text-center">
                                                <a href="${pageContext.request.contextPath}/ressources/view/${ressource.id}" 
                                                   class="btn btn-sm btn-info" title="Voir">
                                                    <i class="fas fa-eye"></i>
                                                </a>
                                                <a href="${pageContext.request.contextPath}/ressources/edit/${ressource.id}" 
                                                   class="btn btn-sm btn-warning" title="Modifier">
                                                    <i class="fas fa-edit"></i>
                                                </a>
                                                <a href="${pageContext.request.contextPath}/ressources/delete/${ressource.id}" 
                                                   class="btn btn-sm btn-danger" 
                                                   onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette ressource ?')"
                                                   title="Supprimer">
                                                    <i class="fas fa-trash"></i>
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                        <div class="mt-3">
                            <p class="text-muted">
                                <i class="fas fa-info-circle"></i> Total: <strong>${ressources.size()}</strong> ressource(s)
                            </p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
