<%@ page language="java" contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <title>Add Student</title>
</head>

<body>

<h2>Add Student</h2>

<form action="addStudent" method="post">

    Name:
    <input type="text" name="name" required>
    <br><br>

    Age:
    <input type="number" name="age" required>
    <br><br>

    City:
    <input type="text" name="city">
    <br><br>

    State:
    <input type="text" name="state">
    <br><br>

    Pincode:
    <input type="text" name="pincode">
    <br><br>

    <input type="submit" value="Save Student">

</form>

<br>

<a href="viewStudents">View Students</a>

</body>
</html>