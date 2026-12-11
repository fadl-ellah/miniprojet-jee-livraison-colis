<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.livraison.web.vue.Html" %>
<%@ include file="/WEB-INF/vues/fragments/entete.jspf" %>
<h1 class="h3 mb-3">Livreurs</h1>

<div class="card p-3 mb-4">
    <h2 class="h5">Enregistrer un livreur</h2>
    <form method="post" action="${pageContext.request.contextPath}/app/livreurs">
        <input type="hidden" name="id" value="${Html.esc(saisie.id)}">
        <div class="row g-2">
            <div class="col-md-5">
                <label class="form-label" for="nom">Nom</label>
                <input class="form-control" type="text" id="nom" name="nom" value="${Html.esc(saisie.nom)}">
                <div class="text-danger">${Html.esc(erreurs['nom'])}</div>
            </div>
            <div class="col-md-4">
                <label class="form-label" for="telephone">Téléphone</label>
                <input class="form-control" type="text" id="telephone" name="telephone"
                       value="${Html.esc(saisie.telephone)}">
                <div class="text-danger">${Html.esc(erreurs['telephone'])}</div>
            </div>
            <div class="col-md-3 d-flex align-items-end">
                <button type="submit" class="btn btn-primary">Enregistrer</button>
            </div>
        </div>
    </form>
</div>

<table class="table table-striped">
    <thead>
        <tr><th>Nom</th><th>Téléphone</th><th>Actions</th></tr>
    </thead>
    <tbody>
    <% for (Object o : (List<?>) request.getAttribute("livreurs")) {
           pageContext.setAttribute("l", o); %>
        <tr>
            <td>${Html.esc(l.nom)}</td>
            <td>${Html.esc(l.telephone)}</td>
            <td class="d-flex gap-1">
                <a class="btn btn-outline-primary btn-sm"
                   href="${pageContext.request.contextPath}/app/livreurs?id=${l.id}">Modifier</a>
                <form method="post" action="${pageContext.request.contextPath}/app/livreurs/supprimer"
                      onsubmit="return confirm('Supprimer ce livreur ?')">
                    <input type="hidden" name="id" value="${l.id}">
                    <button type="submit" class="btn btn-outline-danger btn-sm">Supprimer</button>
                </form>
            </td>
        </tr>
    <% } %>
    </tbody>
</table>
<%@ include file="/WEB-INF/vues/fragments/pied.jspf" %>