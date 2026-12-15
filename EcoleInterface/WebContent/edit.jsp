<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Modification</title>
</head>
<body>
	<h2 class="titre"><c:out value="${editform.title}" /></h2>
	<form class="editform" method="post" action="ControleurPrincipal">
		<input type="hidden" name="idaction" value="${editform.updateAction}" />
		<c:forEach items="${editform.keys}" var="k">
			<input type="hidden" name="${k.key}" value="${fn:escapeXml(k.value)}" />
			<label><c:out value="${k.key}" /> : <b><c:out value="${k.value}" /></b></label>
		</c:forEach>
		<c:forEach items="${editform.fields}" var="f">
			<label><c:out value="${f[1]}" />
				<input type="text" name="${f[0]}" value="${fn:escapeXml(f[2])}" />
			</label>
		</c:forEach>
		<input type="submit" value="Enregistrer" />
		<a class="btn" href="ControleurPrincipal?idaction=${editform.backAction}">Annuler</a>
	</form>
</body>
</html>
