<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="ma.estk.livraison.web.vue.Html" %>
<%@ include file="/WEB-INF/vues/fragments/entete.jspf" %>
<div class="row justify-content-center">
    <div class="col-md-5">
        <h1 class="h3 mb-3">Connexion</h1>
        <% if (request.getAttribute("erreurs") != null) { %>
        <div class="alert alert-danger">${Html.esc(erreurs['_global'])}</div>
        <% } %>
        <form method="post" action="${pageContext.request.contextPath}/app/connexion">
            <div class="mb-3">
                <label class="form-label" for="login">Nom d'utilisateur</label>
                <input class="form-control" type="text" id="login" name="login" required>
            </div>
            <div class="mb-3">
                <label class="form-label" for="motDePasse">Mot de passe</label>
                <input class="form-control" type="password" id="motDePasse" name="motDePasse" required>
            </div>
            <button type="submit" class="btn btn-primary">Se connecter</button>
        </form>
    </div>
</div>
<%@ include file="/WEB-INF/vues/fragments/pied.jspf" %>