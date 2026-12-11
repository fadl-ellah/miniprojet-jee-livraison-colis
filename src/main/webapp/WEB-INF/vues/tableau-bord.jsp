<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.livraison.web.vue.Html" %>
<%@ include file="/WEB-INF/vues/fragments/entete.jspf" %>
<h1 class="h3 mb-4">Tableau de bord</h1>
<div class="row mb-4">
    <div class="col"><div class="card p-3"><div>Total</div><strong>${stats.total}</strong></div></div>
    <div class="col"><div class="card p-3"><div>Livrés</div><strong>${stats.livres}</strong></div></div>
    <div class="col"><div class="card p-3"><div>En cours</div><strong>${stats.enCours}</strong></div></div>
    <div class="col"><div class="card p-3"><div>En attente</div><strong>${stats.enAttente}</strong></div></div>
    <div class="col"><div class="card p-3"><div>Tournées aujourd'hui</div><strong>${tourneesAujourdhui}</strong></div></div>
</div>
<h2 class="h5">Derniers colis</h2>
<table class="table table-striped">
    <thead>
        <tr><th>N° suivi</th><th>Destinataire</th><th>Ville</th><th>Statut</th><th>Créé le</th></tr>
    </thead>
    <tbody>
    <% for (Object o : (List<?>) request.getAttribute("recents")) {
           pageContext.setAttribute("c", o); %>
        <tr>
            <td>${Html.esc(c.numeroSuivi)}</td>
            <td>${Html.esc(c.destinataire)}</td>
            <td>${Html.esc(c.ville)}</td>
            <td>${Html.esc(c.statut)}</td>
            <td>${Html.esc(c.dateCreation)}</td>
        </tr>
    <% } %>
    </tbody>
</table>
<%@ include file="/WEB-INF/vues/fragments/pied.jspf" %>