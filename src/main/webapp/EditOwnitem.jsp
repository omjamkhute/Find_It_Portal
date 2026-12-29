<%-- 
    Document   : EditOwnitem
    Created on : Dec 9, 2026, 7:07:56 PM
    Author     : Asus
--%>

<%@page import="com.mycompany.findit.LostItem"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    <body>

        <%
            LostItem lostitem = (LostItem) request.getAttribute("lostitem");
        %>

        <h1>Edit Registered Data</h1>

        <form action="UpdateOwnItemServlet" method="post">

            <input type="hidden" name="item_id" value="<%=lostitem.getitem_id()%>">

            Item name:<br>
            <input type="text" name="itemname" value="<%=lostitem.getitemname()%>"><br><br>

            Item Type:<br>
            <input type="text" name="itemtype" value="<%=lostitem.getitemtype()%>"><br><br>

            Description:<br>
            <input type="text" name="description" value="<%=lostitem.getdescription()%>"><br><br>

            Lost Location:<br>
            <input type="text" name="lostloc" value="<%=lostitem.getlostloc()%>"><br><br>

            Lost Date:<br>
            <input type="text" name="lostdate" value="<%=lostitem.getlostdate()%>"><br><br>

            Number:<br>
            <input type="text" name="number" value="<%=lostitem.getnumber()%>"><br><br>

            <input type="submit" value="Update Item Data">

        </form>

    </body>


</html>
