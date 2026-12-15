<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Liste de toutes les inscriptions</title>
</head>
<body>
	<h2 class="titre">Liste de toutes les inscriptions</h2>
	<p class="titre"><c:out value="${txterro}" /></p>
	<p class="titre"><c:out value="${txtinfo}" /></p>
	<c:if test="${empty allinscrits and empty txterro}">
		<p class="titre">Aucune inscription.</p>
	</c:if>
	<table class="liste">
		<thead>
			<tr>
				<th>Num&eacute;ro &eacute;l&egrave;ve</th>
				<th>Nom</th>
				<th>Code UV</th>
				<th>Note</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${allinscrits}" var="ins">
				<tr>
					<td><c:out value="${ins.num}" /></td>
					<td><c:out value="${noms[ins.num]}" /></td>
					<td><c:out value="${ins.code}" /></td>
					<td><c:out value="${ins.note}" /></td>
					<td class="actions"><a class="edit" title="Modifier" href="ControleurPrincipal?idaction=editinscrit&amp;num=${fn:escapeXml(ins.num)}&amp;code=${fn:escapeXml(ins.code)}">&#9998;</a>
						<form class="inline" method="post" action="ControleurPrincipal" onsubmit="return confirm('Supprimer cette inscription ?');"><input type="hidden" name="idaction" value="deleteinscrit" /><input type="hidden" name="num" value="${fn:escapeXml(ins.num)}" /><input type="hidden" name="code" value="${fn:escapeXml(ins.code)}" /><button type="submit" class="del" title="Supprimer">&#10006;</button></form></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
