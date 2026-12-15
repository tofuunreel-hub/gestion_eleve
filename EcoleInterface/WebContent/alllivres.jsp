<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Liste de tous les livres</title>
</head>
<body>
	<h2 class="titre">Liste de tous les livres</h2>
	<p class="titre"><c:out value="${txterro}" /></p>
	<p class="titre"><c:out value="${txtinfo}" /></p>
	<c:if test="${empty alllivres and empty txterro}">
		<p class="titre">Aucun livre.</p>
	</c:if>
	<div style="width: 60%; margin: 0 auto 8px auto; display: flex; justify-content: space-between; align-items: center;">
		<form action="ControleurPrincipal?idaction=searchlivre" method="POST" style="margin: 0;">
			<input type="text" name="q" placeholder="Cote" />
			<input type="submit" value="Rechercher"
				style="background: none; border: 1px solid #76F527; color: #76F527; cursor: pointer;" />
			<a href="ControleurPrincipal?idaction=getallLivres">Tous</a>
		</form>
		<button type="button" onclick="var f=document.getElementById('formajout'); f.style.display = (f.style.display === 'none') ? 'block' : 'none';"
			style="background: none; border: 1px solid #76F527; color: #76F527; padding: 3px 12px; cursor: pointer;">Ajouter</button>
	</div>
	<form id="formajout" action="ControleurPrincipal?idaction=addlivre" method="POST"
		style="display: none; width: 60%; margin: 0 auto 15px auto; border: 1px solid #76F527; padding: 10px; text-align: center;">
		<input type="text" name="cote" placeholder="Cote" required />
		<input type="text" name="titre" placeholder="Titre" required />
		<input type="text" name="num" placeholder="Emprunteur (num. eleve, optionnel)" />
		<input type="text" name="datepret" placeholder="Date pret AAAAMMJJ (optionnel)" />
		<input type="submit" value="Valider" style="background: #76F527; border: 1px solid #76F527; color: black;" />
	</form>
	<table class="liste">
		<thead>
			<tr>
				<th>Cote</th>
				<th>Titre</th>
				<th>Emprunteur</th>
				<th>Nom de l'emprunteur</th>
				<th>Date du pr&ecirc;t</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${alllivres}" var="liv">
				<tr>
					<td><c:out value="${liv.cote}" /></td>
					<td><c:out value="${liv.titre}" /></td>
					<td><c:out value="${liv.num}" default="Disponible" /></td>
					<td><c:out value="${noms[liv.num]}" /></td>
					<td><c:if test="${liv.datepret > 0}">
							<c:set var="d" value="${fn:trim(liv.datepret)}" />
							<c:out value="${fn:substring(d, 6, 8)}/${fn:substring(d, 4, 6)}/${fn:substring(d, 0, 4)}" />
						</c:if></td>
					<td class="actions"><a class="edit" title="Modifier" href="ControleurPrincipal?idaction=editlivre&amp;cote=${fn:escapeXml(liv.cote)}">&#9998;</a>
						<form class="inline" method="post" action="ControleurPrincipal" onsubmit="return confirm('Supprimer ce livre ?');"><input type="hidden" name="idaction" value="deletelivre" /><input type="hidden" name="cote" value="${fn:escapeXml(liv.cote)}" /><button type="submit" class="del" title="Supprimer">&#10006;</button></form></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
