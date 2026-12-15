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

	<p class="titre"><c:out value="${txtresult}" /></p>
	<p class="titre"><c:out value="${txtinfo}" /></p>
	<div style="width: 60%; margin: 0 auto 8px auto; display: flex; justify-content: space-between; align-items: center;">
		<form action="ControleurPrincipal?idaction=getelevebynum" method="POST" style="margin: 0;">
			<input type="text" name="numelev" id="numelev" placeholder="Numero Eleve" />
			<input type="submit" value="Rechercher"
				style="background: none; border: 1px solid #76F527; color: #76F527; cursor: pointer;" />
			<a href="ControleurPrincipal?idaction=getallEleves">Tous</a>
		</form>
		<button type="button" id="btnajout" onclick="var f=document.getElementById('formajout'); f.style.display = (f.style.display === 'none') ? 'block' : 'none';"
			style="background: none; border: 1px solid #76F527; color: #76F527; padding: 3px 12px; cursor: pointer;">Ajouter</button>
	</div>
	<form id="formajout" action="ControleurPrincipal?idaction=addEleve" method="POST"
		style="display: none; width: 60%; margin: 0 auto 15px auto; border: 1px solid #76F527; padding: 10px; text-align: center;">
		<input type="text" name="numelev" placeholder="Numero" required />
		<input type="text" name="nomelev" placeholder="Nom" required />
		<input type="text" name="agelev" placeholder="Age" size="4" required />
		<input type="text" name="adresselev" placeholder="Adresse" />
		<input type="submit" value="Valider" style="background: #76F527; border: 1px solid #76F527; color: black;" />
	</form>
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