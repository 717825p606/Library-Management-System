<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.library.model.book"%>

<!DOCTYPE html>
<html>
<head>
<title>View Books</title>
<link rel="stylesheet" href="styles.css">
</head>
<body>

<div class="container">
<h2>All Books</h2>

<table>
<tr>
<th>ID</th><th>Title</th><th>Author</th>
<th>Genre</th><th>Status</th><th>Action</th>
</tr>

<%
List<book> books = (List<book>) request.getAttribute("books");
if (books != null) {
for (book b : books) {
%>
<tr>
<td><%= b.getId() %></td>
<td><%= b.getTitle() %></td>
<td><%= b.getAuthor() %></td>
<td><%= b.getGenre() %></td>
<td><%= b.getStatus() %></td>
<td>
<a href="edit/<%= b.getId() %>">Edit</a> |
<a href="delete/<%= b.getId() %>">Delete</a>
</td>
</tr>
<% } } %>
</table>
</div>

</body>
</html>
