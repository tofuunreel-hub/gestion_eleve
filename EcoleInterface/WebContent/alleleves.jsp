<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.s4m.jee.ecole.beans.Eleve"%>
<!DOCTYPE html>
<html>
<head>
<style>
	c{
        		font-family: monospace;
       }
</style>
<meta charset="ISO-8859-1">
<title>Eleve</title>
</head>
<body>
	<h2 style="width: 100%; text-align: center;">Liste de tous les élèves</h2>
	<form class="titre" action="ControleurPrincipal?idaction=getelevebynum" method="POST">
		Numero Eleve : <input type="text" name="numelev" id="numelev" />
		<input type="submit" value="Rechercher"
			style="background: none; border: 1px solid #76F527; color: #76F527;" />
	</form>
	<p class="titre"><c:out value="${txtresult}" /></p>
	<p class="titre"><c:out value="${txtinfo}" /></p>
	<p class="titre"><a href="ControleurPrincipal?idaction=getallEleves">Afficher tous les eleves</a></p>
	<table style="width: 60%; border: 1px solid #76F527; margin: auto;">
		<thead style="background: #76F527; color: black;">
			<tr>
				<th>Numero</th>
				<th>Nom</th>
				<th>Adresse</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${allelevs}" var="ele">
				<tr>
					<td><c:out value="${ele.num}" /></td>
					<td><c:out value="${ele.nom}" /></td>
					<td><c:out value="${ele.adresse}" /></td>
					<td class="actions"><a class="edit" title="Modifier" href="ControleurPrincipal?idaction=editEleve&amp;num=${fn:escapeXml(ele.num)}">&#9998;</a>
						<form class="inline" method="post" action="ControleurPrincipal" onsubmit="return confirm('Supprimer cet eleve ?');"><input type="hidden" name="idaction" value="deleteEleveBynum" /><input type="hidden" name="num" value="${fn:escapeXml(ele.num)}" /><button type="submit" class="del" title="Supprimer">&#10006;</button></form></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>