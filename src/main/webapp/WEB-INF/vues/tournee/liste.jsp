<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.livraison.domain.Ville" %>
<%@ page import="ma.estk.livraison.web.vue.Html" %>
<%@ include file="/WEB-INF/vues/fragments/entete.jspf" %>
<h1 class="h3 mb-3">Tournées</h1>

<div class="card p-3 mb-4">
    <h2 class="h5">Enregistrer une tournée</h2>
    <form method="post" action="${pageContext.request.contextPath}/app/tournees">
        <input type="hidden" name="id" value="${Html.esc(saisie.id)}">
        <div class="row g-2">
            <div class="col-md-3">
                <label class="form-label" for="date">Date</label>
                <input class="form-control" type="date" id="date" name="date" value="${Html.esc(saisie.date)}">
                <div class="text-danger">${Html.esc(erreurs['date'])}</div>
            </div>
            <div class="col-md-3">
                <label class="form-label" for="ville">Ville</label>
                <select class="form-select" id="ville" name="ville">
                    <option value="">-- Choisir --</option>
                    <% for (Ville v : (Ville[]) request.getAttribute("villes")) {
                           pageContext.setAttribute("v", v); %>
                    <option value="${Html.esc(v.name())}" ${saisie.ville == v.name() ? 'selected' : ''}>${Html.esc(v.libelle)}</option>
                    <% } %>
                </select>
                <div class="text-danger">${Html.esc(erreurs['ville'])}</div>
            </div>
            <div class="col-md-4">
                <label class="form-label" for="livreurId">Livreur</label>
                <select class="form-select" id="livreurId" name="livreurId">
                    <option value="">-- Choisir --</option>
                    <% for (Object o : (List<?>) request.getAttribute("livreurs")) {
                           pageContext.setAttribute("l", o); %>
                    <option value="${l.id}" ${saisie.livreurId == l.id ? 'selected' : ''}>${Html.esc(l.nom)}</option>
                    <% } %>
                </select>
                <div class="text-danger">${Html.esc(erreurs['livreurId'])}</div>
            </div>
            <div class="col-md-2 d-flex align-items-end">
                <button type="submit" class="btn btn-primary">Enregistrer</button>
            </div>
        </div>
    </form>
</div>

<table class="table table-striped">
    <thead>
        <tr><th>Date</th><th>Ville</th><th>Livreur</th><th>Colis</th><th>Actions</th></tr>
    </thead>
    <tbody>
    <% for (Object o : (List<?>) request.getAttribute("tournees")) {
           pageContext.setAttribute("t", o); %>
        <tr>
            <td>${Html.esc(t.date)}</td>
            <td>${Html.esc(t.ville)}</td>
            <td>${Html.esc(t.livreurNom)}</td>
            <td>${Html.esc(t.capacite)}</td>
            <td class="d-flex gap-1">
                <a class="btn btn-outline-secondary btn-sm"
                   href="${pageContext.request.contextPath}/app/tournees/detail?id=${t.id}">Détail</a>
                <a class="btn btn-outline-primary btn-sm"
                   href="${pageContext.request.contextPath}/app/tournees?id=${t.id}">Modifier</a>
                <form method="post" action="${pageContext.request.contextPath}/app/tournees/supprimer"
                      onsubmit="return confirm('Supprimer cette tournée ?')">
                    <input type="hidden" name="id" value="${t.id}">
                    <button type="submit" class="btn btn-outline-danger btn-sm">Supprimer</button>
                </form>
            </td>
        </tr>
    <% } %>
    </tbody>
</table>
<%@ include file="/WEB-INF/vues/fragments/pied.jspf" %>