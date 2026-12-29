<%-- 
    Document   : register
    Created on : Nov 30, 2026, 6:58:06 PM
    Author     : Asus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.findit.User" %>
<%
    User user = (User) request.getAttribute("user");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>welcome Page</title>
    </head>
    <body>
        <h1>Donee</h1> 
        <a href="EditProfileServlet?id=<%=user.getid()%>"> Update profile</a>

    </body>
</html>
