<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Search Eleve</title>
</head>
<body>
	<div align="center">
		<h1 class="pgtitre">Rechercher le numero de l'eleve</h1>
		<form name="id" class="form"
			action="ControleurPrincipal?idaction=getelevebynum" method="POST">
			<table>
				<tr>
					<td width="120px">Numero Eleve :</td>
					<td><input type="text" name="numelev" id="numelev" /></td>

					<td width="120px"><input type="submit" value="Valider"
						class="submit" style="background: none; border: 1px solid #76F527;" /></td>
			</table>
		</form>
		<br>
	</div>
</body>
</html>