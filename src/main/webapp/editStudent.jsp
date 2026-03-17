<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="model.Student" %>

<%

    Student s = (Student) request.getAttribute("student");

%>

<html>

<head>
    <title>Edit Student</title>
</head>

<body>

<h2>Edit Student</h2>

<form action="updateStudent" method="post">

    <input type="hidden" name="id" value="<%= s.getId() %>">

    Name:
    <input type="text" name="name" value="<%= s.getName() %>">
    <br><br>

    Age:
    <input type="number" name="age" value="<%= s.getAge() %>">
    <br><br>

    City:
    <input type="text" name="city"
           value="<%= s.getAddress()!=null ? s.getAddress().getCity() : "" %>">
    <br><br>

    State:
    <input type="text" name="state"
           value="<%= s.getAddress()!=null ? s.getAddress().getState() : "" %>">
    <br><br>

    Pincode:
    <input type="text" name="pincode"
           value="<%= s.getAddress()!=null ? s.getAddress().getPincode() : "" %>">
    <br><br>

    <input type="submit" value="Update Student">

</form>

</body>
</html>