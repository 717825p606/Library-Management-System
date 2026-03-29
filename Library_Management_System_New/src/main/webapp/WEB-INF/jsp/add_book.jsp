<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Add Book</title>
<link rel="stylesheet" href="styles.css">
</head>
<body>

<div class="container">
<h2>Add Book</h2>

<form action="addBook" method="post">
<input type="text" name="title" placeholder="Title" required><br>
<input type="text" name="author" placeholder="Author" required><br>
<input type="text" name="genre" placeholder="Genre" required><br>

<select name="status">
<option value="Available">Available</option>
<option value="Borrowed">Borrowed</option>
</select><br>

<button type="submit">Add Book</button>
</form>
</div>

</body>
</html>