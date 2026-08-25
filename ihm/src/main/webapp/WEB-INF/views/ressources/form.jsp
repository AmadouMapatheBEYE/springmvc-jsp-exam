<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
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
            <div class="col-md-8 mx-auto">
                <div class="card">
                    <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
                        <h1 class="card-title mb-0">
                            <i class="fas fa-edit"></i> ${titre}
                        </h1>
                        <a href="<c:url value='/ressources' />" class="btn btn-light">
                            <i class="fas fa-arrow-left"></i> Retour
                        </a>
                    </div>
                    <div class="card-body">
                        <c:url var="actionUrl" value="${ressource.id != null ? '/ressources/edit/'.concat(ressource.id) : '/ressources/create'}" />
                        
                        <form:form modelAttribute="ressource" action="${actionUrl}" method="post">
                            <div class="mb-3">
                                <form:label path="id" class="form-label">ID</form:label>
                                <form:input path="id" class="form-control" 
                                           placeholder="Laissez vide pour génération automatique"
                                           readonly="${ressource.id != null}"/>
                                <form:errors path="id" class="text-danger"/>
                            </div>
                            
                            <div class="mb-3">
                                <form:label path="nom" class="form-label">Nom *</form:label>
                                <form:input path="nom" class="form-control" 
                                           placeholder="Nom de la ressource"/>
                                <form:errors path="nom" class="text-danger"/>
                            </div>
                            
                            <div class="mb-3">
                                <form:label path="nature" class="form-label">Nature *</form:label>
                                <form:select path="nature" class="form-select">
                                    <form:option value="">-- Sélectionner une nature --</form:option>
                                    <form:option value="Matériel">Matériel</form:option>
                                    <form:option value="Logiciel">Logiciel</form:option>
                                    <form:option value="Humain">Humain</form:option>
                                    <form:option value="Financier">Financier</form:option>
                                    <form:option value="Autre">Autre</form:option>
                                </form:select>
                                <form:errors path="nature" class="text-danger"/>
                            </div>
                            
                            <div class="mb-3">
                                <div class="form-check">
                                    <form:checkbox path="etat" class="form-check-input" id="etat"/>
                                    <form:label path="etat" class="form-check-label" for="etat">
                                        Ressource active
                                    </form:label>
                                </div>
                                <form:errors path="etat" class="text-danger"/>
                            </div>
                            
                            <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                                <a href="<c:url value='/ressources' />" class="btn btn-secondary me-md-2">
                                    Annuler
                                </a>
                                <button type="submit" class="btn btn-primary">
                                    <i class="fas fa-save"></i> 
                                    ${ressource.id != null ? 'Modifier' : 'Créer'}
                                </button>
                            </div>
                        </form:form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://kit.fontawesome.com/a076d05399.js"></script>
</body>
</html>