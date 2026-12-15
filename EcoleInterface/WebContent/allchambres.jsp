<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Liste de toutes les chambres</title>
</head>
<body>
	<h2 class="titre">Liste de toutes les chambres</h2>
	<p class="titre"><c:out value="${txterro}" /></p>
	<p class="titre"><c:out value="${txtinfo}" /></p>
	<c:if test="${empty allchambres and empty txterro}">
		<p class="titre">Aucune chambre.</p>
	</c:if>
	<div style="width: 60%; margin: 0 auto 8px auto; display: flex; justify-content: space-between; align-items: center;">
		<form action="ControleurPrincipal?idaction=searchchambre" method="POST" style="margin: 0;">
			<input type="text" name="q" placeholder="Numero chambre" />
			<input type="submit" value="Rechercher"
				style="background: none; border: 1px solid #76F527; color: #76F527; cursor: pointer;" />
			<a href="ControleurPrincipal?idaction=getallChambres">Tous</a>
		</form>
		<button type="button" onclick="var f=document.getElementById('formajout'); f.style.display = (f.style.display === 'none') ? 'block' : 'none';"
			style="background: none; border: 1px solid #76F527; color: #76F527; padding: 3px 12px; cursor: pointer;">Ajouter</button>
	</div>
	<form id="formajout" action="ControleurPrincipal?idaction=addchambre" method="POST"
		style="display: none; width: 60%; margin: 0 auto 15px auto; border: 1px solid #76F527; padding: 10px; text-align: center;">
		<input type="text" name="no" placeholder="Numero" required />
		<input type="text" name="prix" placeholder="Prix" required />
		<input type="text" name="num" placeholder="Occupant (num. eleve, optionnel)" />
		<input type="submit" value="Valider" style="background: #76F527; border: 1px solid #76F527; color: black;" />
	</form>
	<table class="liste">
		<thead>
			<tr>
				<th>Num&eacute;ro</th>
				<th>Prix</th>
				<th>Occupant</th>
				<th>Nom de l'occupant</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${allchambres}" var="ch">
				<tr>
					<td><c:out value="${ch.no}" /></td>
					<td><c:out value="${ch.prix}" /> &euro;</td>
					<td><c:out value="${ch.num}" default="Libre" /></td>
					<td><c:out value="${noms[ch.num]}" /></td>
					<td class="actions"><a class="edit" title="Modifier" href="ControleurPrincipal?idaction=editchambre&amp;no=${fn:escapeXml(ch.no)}">&#9998;</a>
						<form class="inline" method="post" action="ControleurPrincipal" onsubmit="return confirm('Supprimer cette chambre ?');"><input type="hidden" name="idaction" value="deletechambre" /><input type="hidden" name="no" value="${fn:escapeXml(ch.no)}" /><button type="submit" class="del" title="Supprimer">&#10006;</button></form></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
