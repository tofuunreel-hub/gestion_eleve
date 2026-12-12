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
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${allchambres}" var="ch">
				<tr>
					<td><c:out value="${ch.no}" /></td>
					<td><c:out value="${ch.prix}" /> &euro;</td>
					<td><c:out value="${ch.num}" default="Libre" /></td>
					<td><c:out value="${noms[ch.num]}" /></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
