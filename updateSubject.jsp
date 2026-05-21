<%-- 
    Document   : updateSubject
    Created on : 21 May 2026, 9:44:28 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<form action="../SubjectServlet" method="POST">

<input type="hidden" name="action" value="update">
<input type="hidden" name="id" value="<%= request.getParameter("id") %>">

Subject Code:
<input type="text" name="subjectCode"><br>

Subject Name:
<input type="text" name="subjectName"><br>

<input type="submit" value="Update">

</form>