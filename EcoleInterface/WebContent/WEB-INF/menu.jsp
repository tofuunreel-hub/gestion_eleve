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
        
</style>
</head>
<body>
	<img src="resources/campus.jpg" alt="Campus School of Engineering">
	<ul>
		<li><a href="index.jsp"><span class="hover">[</span>Menu<span class="hover">]</span></a></li>
		<li><a href="addeleve.jsp"><span class="hover">[</span>Add Eleve<span class="hover">]</span></a></li>
		<li><a href="alleleveform.jsp"><span class="hover">[</span>All Eleves<span class="hover">]</span></a></li>
		<li><a href="searcheleve.jsp"><span class="hover">[</span>Search Eleve<span class="hover">]</span></a></li>
	</ul>
</body>
</html>
