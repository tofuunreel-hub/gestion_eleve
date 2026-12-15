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
