<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.livraison.domain.UtilisateurSession" %>
<%@ page import="ma.estk.livraison.domain.Ville" %>
<%@ page import="ma.estk.livraison.web.vue.Html" %>
<%@ include file="/WEB-INF/vues/fragments/entete.jspf" %>
<% boolean admin = ((UtilisateurSession) session.getAttribute("user")).isAdmin(); %>
<h1 class="h3 mb-3">Colis</h1>

<form method="get" action="${pageContext.request.contextPath}/app/colis" class="row g-2 mb-4">
    <div class="col-md-5">
        <input class="form-control" type="text" name="q" placeholder="Numéro, expéditeur ou destinataire"
               value="${Html.esc(q)}">
    </div>
    <div class="col-md-3">
        <select class="form-select" name="livre">
            <option value="">Tous</option>
            <option value="true" ${livre == 'true' ? 'selected' : ''}>Livrés</option>
            <option value="false" ${livre == 'false' ? 'selected' : ''}>Non livrés</option>
        </select>
    </div>
    <div class="col-md-2">
        <button type="submit" class="btn btn-secondary">Rechercher</button>
    </div>
</form>

<% if (admin) { %>
<div class="card p-3 mb-4">
    <h2 class="h5">Enregistrer un colis</h2>
    <form method="post" action="${pageContext.request.contextPath}/app/colis">
        <input type="hidden" name="id" value="${Html.esc(saisie.id)}">
        <div class="row g-2">
            <div class="col-md-4">
                <label class="form-label" for="numeroSuivi">N° de suivi</label>
                <input class="form-control" type="text" id="numeroSuivi" name="numeroSuivi"
                       value="${Html.esc(saisie.numeroSuivi)}" placeholder="P-001">
                <div class="text-danger">${Html.esc(erreurs['numeroSuivi'])}</div>
            </div>
            <div class="col-md-4">
                <label class="form-label" for="expediteur">Expéditeur</label>
                <input class="form-control" type="text" id="expediteur" name="expediteur"
                       value="${Html.esc(saisie.expediteur)}">
                <div class="text-danger">${Html.esc(erreurs['expediteur'])}</div>
            </div>
            <div class="col-md-4">
                <label class="form-label" for="destinataire">Destinataire</label>
                <input class="form-control" type="text" id="destinataire" name="destinataire"
                       value="${Html.esc(saisie.destinataire)}">
                <div class="text-danger">${Html.esc(erreurs['destinataire'])}</div>
            </div>
            <div class="col-md-6">
                <label class="form-label" for="adresse">Adresse</label>
                <input class="form-control" type="text" id="adresse" name="adresse"
                       value="${Html.esc(saisie.adresse)}">
                <div class="text-danger">${Html.esc(erreurs['adresse'])}</div>
            </div>
            <div class="col-md-4">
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
            <div class="col-md-2 d-flex align-items-end">
                <button type="submit" class="btn btn-primary">Enregistrer</button>
            </div>
        </div>
        <div class="text-danger mt-2">${Html.esc(erreurs['_global'])}</div>
    </form>
</div>
<% } %>

<table class="table table-striped">
    <thead>
        <tr>
            <th>N° suivi</th><th>Expéditeur</th><th>Destinataire</th><th>Adresse</th>
            <th>Ville</th><th>Statut</th><th>Tournée</th><th>Actions</th>
        </tr>
    </thead>
    <tbody>
    <% for (Object o : (List<?>) request.getAttribute("colis")) {
           pageContext.setAttribute("c", o); %>
        <tr>
            <td>${Html.esc(c.numeroSuivi)}</td>
            <td>${Html.esc(c.expediteur)}</td>
            <td>${Html.esc(c.destinataire)}</td>
            <td>${Html.esc(c.adresse)}</td>
            <td>${Html.esc(c.ville)}</td>
            <td>${Html.esc(c.statut)}</td>
            <td>${Html.esc(c.tournee)}</td>
            <td class="d-flex gap-1">
                <% if (((ma.estk.livraison.web.dto.ColisVue) pageContext.getAttribute("c")).isLivrable()) { %>
                <form method="post" action="${pageContext.request.contextPath}/app/colis/livrer">
                    <input type="hidden" name="id" value="${c.id}">
                    <button type="submit" class="btn btn-success btn-sm">Livrer</button>
                </form>
                <% } %>
                <% if (admin && ((ma.estk.livraison.web.dto.ColisVue) pageContext.getAttribute("c")).isModifiable()) { %>
                <a class="btn btn-outline-primary btn-sm"
                   href="${pageContext.request.contextPath}/app/colis?id=${c.id}">Modifier</a>
                <form method="post" action="${pageContext.request.contextPath}/app/colis/supprimer"
                      onsubmit="return confirm('Supprimer ce colis ?')">
                    <input type="hidden" name="id" value="${c.id}">
                    <button type="submit" class="btn btn-outline-danger btn-sm">Supprimer</button>
                </form>
                <% } %>
            </td>
        </tr>
    <% } %>
    </tbody>
</table>
<%@ include file="/WEB-INF/vues/fragments/pied.jspf" %>