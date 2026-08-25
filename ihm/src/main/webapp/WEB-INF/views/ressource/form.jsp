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
                    <div class="card-header bg-primary text-white">
                        <h3>
                            <i class="fas fa-${isEdit ? 'edit' : 'plus'}"></i> 
                            ${pageTitle}
                        </h3>
                    </div>
                    <div class="card-body">
                        <!-- Messages d'erreur -->
                        <c:if test="${not empty errorMessage}">
                            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                                <i class="fas fa-exclamation-circle"></i> ${errorMessage}
                                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                            </div>
                        </c:if>

                        <!-- Formulaire -->
                        <form action="${pageContext.request.contextPath}/ressources/${isEdit ? 'update' : 'save'}" 
                              method="post">
                            
                            <!-- ID (lecture seule en mode édition, input en mode création) -->
                            <div class="mb-3">
                                <label for="id" class="form-label">
                                    <i class="fas fa-hashtag"></i> Identifiant *
                                </label>
                                <c:choose>
                                    <c:when test="${isEdit}">
                                        <input type="text" class="form-control" id="id" name="id" 
                                               value="${ressource.id}" readonly required>
                                    </c:when>
                                    <c:otherwise>
                                        <input type="text" class="form-control" id="id" name="id" 
                                               value="${ressource.id}" required 
                                               placeholder="Ex: RES001">
                                        <div class="form-text">
                                            L'identifiant doit être unique et ne pourra pas être modifié
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <!-- Nom -->
                            <div class="mb-3">
                                <label for="nom" class="form-label">
                                    <i class="fas fa-tag"></i> Nom *
                                </label>
                                <input type="text" class="form-control" id="nom" name="nom" 
                                       value="${ressource.nom}" required 
                                       placeholder="Ex: Ordinateur portable">
                            </div>

                            <!-- Nature -->
                            <div class="mb-3">
                                <label for="nature" class="form-label">
                                    <i class="fas fa-layer-group"></i> Nature *
                                </label>
                                <select class="form-select" id="nature" name="nature" required>
                                    <option value="">-- Sélectionnez une nature --</option>
                                    <option value="Matériel" ${ressource.nature == 'Matériel' ? 'selected' : ''}>
                                        Matériel
                                    </option>
                                    <option value="Logiciel" ${ressource.nature == 'Logiciel' ? 'selected' : ''}>
                                        Logiciel
                                    </option>
                                    <option value="Humaine" ${ressource.nature == 'Humaine' ? 'selected' : ''}>
                                        Humaine
                                    </option>
                                    <option value="Financière" ${ressource.nature == 'Financière' ? 'selected' : ''}>
                                        Financière
                                    </option>
                                    <option value="Autre" ${ressource.nature == 'Autre' ? 'selected' : ''}>
                                        Autre
                                    </option>
                                </select>
                            </div>

                            <!-- État -->
                            <div class="mb-3">
                                <label class="form-label">
                                    <i class="fas fa-toggle-on"></i> État
                                </label>
                                <div class="form-check form-switch">
                                    <input class="form-check-input" type="checkbox" id="etat" name="etat" 
                                           ${ressource.etat ? 'checked' : ''} value="true">
                                    <label class="form-check-label" for="etat">
                                        <span id="etatLabel">${ressource.etat ? 'Disponible' : 'Non disponible'}</span>
                                    </label>
                                </div>
                                <div class="form-text">
                                    Cochez si la ressource est disponible
                                </div>
                            </div>

                            <!-- Boutons d'action -->
                            <div class="d-grid gap-2 d-md-flex justify-content-md-end mt-4">
                                <a href="${pageContext.request.contextPath}/ressources" 
                                   class="btn btn-secondary">
                                    <i class="fas fa-times"></i> Annuler
                                </a>
                                <button type="submit" class="btn btn-primary">
                                    <i class="fas fa-save"></i> ${isEdit ? 'Mettre à jour' : 'Enregistrer'}
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Mettre à jour le label de l'état dynamiquement
        document.getElementById('etat').addEventListener('change', function() {
            document.getElementById('etatLabel').textContent = 
                this.checked ? 'Disponible' : 'Non disponible';
        });
    </script>
</body>
</html>
