<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.livraison.web.vue.Html" %>
<%@ include file="/WEB-INF/vues/fragments/entete.jspf" %>
<a href="${pageContext.request.contextPath}/app/tournees">&larr; Retour aux tournées</a>
<h1 class="h3 my-3">Tournée du ${Html.esc(tournee.date)} - ${Html.esc(tournee.ville)}</h1>
<p>Livreur : <strong>${Html.esc(tournee.livreurNom)}</strong> | Colis : <strong>${Html.esc(tournee.capacite)}</strong></p>

<div class="card p-3 mb-4">
    <h2 class="h5">Affecter un colis</h2>
    <form method="post" action="${pageContext.request.contextPath}/app/tournees/affecter" class="row g-2">
        <input type="hidden" name="id" value="${tournee.id}">
        <div class="col-md-8">
            <select class="form-select" name="colisId">
                <% for (Object o : (List<?>) request.getAttribute("disponibles")) {
                       pageContext.setAttribute("d", o); %>
                <option value="${d.id}">${Html.esc(d.numeroSuivi)} - ${Html.esc(d.destinataire)} (${Html.esc(d.adresse)})</option>
                <% } %>
            </select>
        </div>
        <div class="col-md-4">
            <button type="submit" class="btn btn-primary">Affecter</button>
        </div>
    </form>
</div>

<h2 class="h5">Colis de la tournée</h2>
<table class="table table-striped">
    <thead>
        <tr><th>N° suivi</th><th>Destinataire</th><th>Adresse</th><th>Statut</th></tr>
    </thead>
    <tbody>
    <% for (Object o : (List<?>) request.getAttribute("colisTournee")) {
           pageContext.setAttribute("c", o); %>
        <tr>
            <td>${Html.esc(c.numeroSuivi)}</td>
            <td>${Html.esc(c.destinataire)}</td>
            <td>${Html.esc(c.adresse)}</td>
            <td>${Html.esc(c.statut)}</td>
        </tr>
    <% } %>
    </tbody>
</table>
<%@ include file="/WEB-INF/vues/fragments/pied.jspf" %>