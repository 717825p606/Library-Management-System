<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.library.model.book"%>

<!DOCTYPE html>
<html>
<head>
<title>Update Book</title>
<link rel="stylesheet" href="styles.css">
</head>
<body>

<div class="container">
<h2>Update Book</h2>

<%
book b = (book) request.getAttribute("book");
%>

<form action="/update" method="post">
<input type="hidden" name="id" value="<%= b.getId() %>">

<input type="text" name="title" value="<%= b.getTitle() %>" required><br>
<input type="text" name="author" value="<%= b.getAuthor() %>" required><br>
<input type="text" name="genre" value="<%= b.getGenre() %>" required><br>

<select name="status">
<option <%= b.getStatus().equals("Available") ? "selected" : "" %>>Available</option>
<option <%= b.getStatus().equals("Borrowed") ? "selected" : "" %>>Borrowed</option>
</select><br>

<button type="submit">Update</button>
</form>
</div>

</body>
</html>