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
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card">
                    <div class="card-header bg-info text-white">
                        <h3>
                            <i class="fas fa-eye"></i> ${pageTitle}
                        </h3>
                    </div>
                    <div class="card-body">
                        <div class="row mb-3">
                            <div class="col-md-4">
                                <strong><i class="fas fa-hashtag"></i> Identifiant:</strong>
                            </div>
                            <div class="col-md-8">
                                <span class="badge bg-secondary fs-6">${ressource.id}</span>
                            </div>
                        </div>

                        <div class="row mb-3">
                            <div class="col-md-4">
                                <strong><i class="fas fa-tag"></i> Nom:</strong>
                            </div>
                            <div class="col-md-8">
                                ${ressource.nom}
                            </div>
                        </div>

                        <div class="row mb-3">
                            <div class="col-md-4">
                                <strong><i class="fas fa-layer-group"></i> Nature:</strong>
                            </div>
                            <div class="col-md-8">
                                <span class="badge bg-info fs-6">${ressource.nature}</span>
                            </div>
                        </div>

                        <div class="row mb-3">
                            <div class="col-md-4">
                                <strong><i class="fas fa-toggle-on"></i> État:</strong>
                            </div>
                            <div class="col-md-8">
                                <c:choose>
                                    <c:when test="${ressource.etat}">
                                        <span class="badge bg-success fs-6">
                                            <i class="fas fa-check"></i> Disponible
                                        </span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-warning fs-6">
                                            <i class="fas fa-times"></i> Non disponible
                                        </span>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>

                        <!-- Boutons d'action -->
                        <div class="d-grid gap-2 d-md-flex justify-content-md-end mt-4">
                            <a href="${pageContext.request.contextPath}/ressources" 
                               class="btn btn-secondary">
                                <i class="fas fa-arrow-left"></i> Retour à la liste
                            </a>
                            <a href="${pageContext.request.contextPath}/ressources/edit/${ressource.id}" 
                               class="btn btn-warning">
                                <i class="fas fa-edit"></i> Modifier
                            </a>
                            <a href="${pageContext.request.contextPath}/ressources/delete/${ressource.id}" 
                               class="btn btn-danger"
                               onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette ressource ?')">
                                <i class="fas fa-trash"></i> Supprimer
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
