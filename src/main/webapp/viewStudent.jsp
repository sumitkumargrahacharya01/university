<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Student" %>

<html>
<head>
    <title>View Students</title>
</head>

<body>

<h2>Student List</h2>

<a href="addStudent.jsp">Add New Student</a>

<br><br>

<table border="1">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Age</th>
        <th>City</th>
        <th>State</th>
        <th>Pincode</th>
        <th>Action</th>
    </tr>

    <%

        List<Student> students = (List<Student>) request.getAttribute("students");

        if(students != null){
            for(Student s : students){

    %>

    <tr>

        <td><%= s.getId() %></td>
        <td><%= s.getName() %></td>
        <td><%= s.getAge() %></td>

        <td><%= s.getAddress()!=null ? s.getAddress().getCity() : "" %></td>
        <td><%= s.getAddress()!=null ? s.getAddress().getState() : "" %></td>
        <td><%= s.getAddress()!=null ? s.getAddress().getPincode() : "" %></td>

        <td>

            <a href="editStudent?id=<%=s.getId()%>">Edit</a>

            |

            <a href="deleteStudent?id=<%=s.getId()%>">Delete</a>

        </td>

    </tr>

    <%

            }

        }

    %>

</table>

</body>
</html>