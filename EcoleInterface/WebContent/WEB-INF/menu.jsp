<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<style>
        body {
                margin: 0;
				background-color: black;
				color: green;
        }
        img {
                display: block;
                width: 100%;
                height: 320px;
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
        		color: green;
        		text-decoration: none;
        		font-family: Lucida Console;
        }
        a:hover{
        		font-weight: bold;
        }
        
</style>
</head>
<body>
	<img src="resources/campus.jpg" alt="Campus School of Engineering">
	<ul>
		<li><a href="index.jsp">Menu</a></li>
		<li><a href="addeleve.jsp">Add Eleve</a></li>
		<li><a href="alleleveform.jsp">All Eleves</a></li>
		<li><a href="searcheleve.jsp">Search Eleve</a></li>
	</ul>
</body>
</html>