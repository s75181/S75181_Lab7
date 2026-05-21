<%-- 
    Document   : registerSubject
    Created on : 21 May 2026, 9:44:07 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<form action="../SubjectServlet" method="POST">

<input type="hidden" name="action" value="add">

Subject Code:
<input type="text" name="subjectCode"><br>

Subject Name:
<input type="text" name="subjectName"><br>

<input type="submit" value="Register Subject">

</form>