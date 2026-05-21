<%-- 
    Document   : viewSubjects
    Created on : 21 May 2026, 9:44:59 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.*"%>
<%@page import="com.lab.bean.SubjectBean"%>
<%@page import="com.lab.dao.SubjectDAO"%>
<%@page import="com.lab.bean.StudentBean"%>

<%
    // ================= SESSION CHECK =================
    StudentBean user = (StudentBean) session.getAttribute("loggedUser");

    if (user == null) {
        response.sendRedirect("../login.html");
        return;
    }

    String matricNo = user.getMatricNo();

    // ================= LOAD DATA =================
    SubjectDAO dao = new SubjectDAO();
    List<SubjectBean> list = dao.getSubjects(matricNo);
%>

<!DOCTYPE html>
<html>
<head>
    <title>View Subjects</title>
</head>
<body>

<h2>Your Registered Subjects</h2>

<a href="registerSubject.jsp">+ Add New Subject</a>
<br><br>

<table border="1" cellpadding="10">

    <tr>
        <th>Subject Code</th>
        <th>Subject Name</th>
        <th>Action</th>
    </tr>

<%
    for (SubjectBean s : list) {
%>

    <tr>
        <td><%= s.getSubjectCode() %></td>
        <td><%= s.getSubjectName() %></td>
        <td>

            <!-- DELETE -->
            <a href="../SubjectServlet?action=delete&id=<%= s.getId() %>"
               onclick="return confirm('Are you sure to delete?')">
               Delete
            </a>

            |

            <!-- EDIT -->
            <a href="updateSubject.jsp?id=<%= s.getId() %>">
               Edit
            </a>

        </td>
    </tr>

<%
    }
%>

</table>

</body>
</html>