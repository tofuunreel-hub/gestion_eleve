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
