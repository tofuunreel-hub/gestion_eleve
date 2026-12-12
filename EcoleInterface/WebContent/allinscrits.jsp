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
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${allinscrits}" var="ins">
				<tr>
					<td><c:out value="${ins.num}" /></td>
					<td><c:out value="${noms[ins.num]}" /></td>
					<td><c:out value="${ins.code}" /></td>
					<td><c:out value="${ins.note}" /></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
