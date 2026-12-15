<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Liste de toutes les UV</title>
</head>
<body>
	<h2 class="titre">Liste de toutes les UV</h2>
	<p class="titre"><c:out value="${txterro}" /></p>
	<p class="titre"><c:out value="${txtinfo}" /></p>
	<c:if test="${empty alluvs and empty txterro}">
		<p class="titre">Aucune UV.</p>
	</c:if>
	<table class="liste">
		<thead>
			<tr>
				<th>Code</th>
				<th>Nombre d'heures</th>
				<th>Coordonn&eacute;es</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${alluvs}" var="uv">
				<tr>
					<td><c:out value="${uv.code}" /></td>
					<td><c:out value="${uv.nbh}" /></td>
					<td><c:out value="${uv.coord}" /></td>
					<td class="actions"><a class="edit" title="Modifier" href="ControleurPrincipal?idaction=edituv&amp;code=${fn:escapeXml(uv.code)}">&#9998;</a>
						<form class="inline" method="post" action="ControleurPrincipal" onsubmit="return confirm('Supprimer cette UV ?');"><input type="hidden" name="idaction" value="deleteuv" /><input type="hidden" name="code" value="${fn:escapeXml(uv.code)}" /><button type="submit" class="del" title="Supprimer">&#10006;</button></form></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
