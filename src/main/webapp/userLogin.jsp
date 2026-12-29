<%-- 
    Document   : userLogin
    Created on : Dec 2, 2026, 6:30:21 PM
    Author     : Asus
--%>

<%@page import="com.mycompany.findit.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<% User user = (User) request.getAttribute("user"); %> 

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>User Login Page</title>
        <link rel="stylesheet" href="css/userlogin.css">
    </head>
    <body>
    <h1>FindIt – Lost and Found Management Portal</h1>
    <h1>User Login Result</h1>



    <div>
        <ul class="navbar">
            <li><a href="HomePage.html">Home</a></li>
            <li><a href="contact.html">Contact</a></li>
            <li><a href="login.html">Login</a></li>
            <li><a href="userReg.html">Register</a></li>



        </ul>
    </div>



    <div class="profile">



        <div class="user-details">

            <p><strong>User ID:</strong> <%=user.getid()%></p>

            <p><strong>Name:</strong> <%=user.getusername()%></p>

            <p><strong>Email:</strong> <%=user.getemail()%></p>

            <p><strong>Mobile:</strong> <%=user.getmobileno()%></p>

            <p><strong>Address:</strong> <%=user.getaddress()%></p>

        </div>



        <div class="actions">

            <a href="lostitem.jsp?id=<%=user.getid()%>&username=<%=user.getusername()%>" class="btn">
                Report Lost Item
            </a>


            <a href="lostitemDataServlet?id=<%=user.getid()%>&username=<%=user.getusername()%>" class="btn">
                Lost_Item_Log
            </a>
<!-- pass user id and name-->
            <a href="itemsAll.jsp?id=<%=user.getid()%>&username=<%=user.getusername()%>" class="btn">
                All Lost Item
            </a>

            <a href="EditProfileServlet?id=<%=user.getid()%>" class="btn">Update Profile</a>


        </div>

    </div>



    <footer class="footer">
        <div class="footer-content">
            <p><strong>Developed By :</strong> JK Intern Om U Jamkhute</p>
        </div>
    </footer>

</body>
</html>
