<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<style>
        body {
        		width: 100%;
        		height: 100%;
                margin: 0;
				background-color: black;
				color: #76F527;
        }
        img {
                display: block;
                width: 100%;
                height: 220px;
                object-fit: cover;
        }
        ul {
                display: flex;
                flex-wrap: wrap;
                justify-content: space-around;
                list-style: none;
                margin: 0;
                padding: 15px;
        }
        a{
        		color: #76F527;
        		text-decoration: none;
        		font-family: Lucida Console;
        }
        .hover{
        		color: black;
        }
        a:hover .hover{
        		color: #76F527;
        }
        .titre{
        		text-align: center;
        }
        .liste{
        		width: 60%;
        		margin: auto;
        		border: 1px solid #76F527;
        		text-align: center;
        }
        .actions{ text-align: center; white-space: nowrap; }
        .edit, .del{ cursor: pointer; margin: 0 6px; font-size: 1em; }
        .del{ background: none; border: none; padding: 0; }
        form.inline{ display: inline; }
        .editform{ width: 40%; margin: 20px auto; }
        .editform label{ display: block; margin-top: 10px; }
        .editform input[type=text]{ width: 100%; box-sizing: border-box; }
        .editform input[type=submit], .editform a.btn{ margin-top: 15px; background: none; border: 1px solid #76F527; color: #76F527; padding: 3px 10px; }
        .edit{ color: #76F527; }
        .del{ color: #ff4d4d; }
        .liste th{
        		background: #76F527;
        		color: black;
        }
</style>
</head>
<body>
	<img src="resources/campus.jpg" alt="Campus School of Engineering">
	<ul>
		<li><a href="index.jsp"><span class="hover">[</span>Menu<span class="hover">]</span></a></li>
		<li><a href="addeleve.jsp"><span class="hover">[</span>Add Eleve<span class="hover">]</span></a></li>
		<li><a href="ControleurPrincipal?idaction=getallEleves"><span class="hover">[</span>Eleves<span class="hover">]</span></a></li>
		<li><a href="ControleurPrincipal?idaction=getallChambres"><span class="hover">[</span>Chambres<span class="hover">]</span></a></li>
		<li><a href="ControleurPrincipal?idaction=getallLivres"><span class="hover">[</span>Livres<span class="hover">]</span></a></li>
		<li><a href="ControleurPrincipal?idaction=getallUvs"><span class="hover">[</span>UV<span class="hover">]</span></a></li>
		<li><a href="ControleurPrincipal?idaction=getallInscrits"><span class="hover">[</span>Inscriptions<span class="hover">]</span></a></li>
	</ul>
</body>
</html>
