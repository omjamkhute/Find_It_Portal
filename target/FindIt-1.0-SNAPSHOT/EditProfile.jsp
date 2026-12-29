<%-- 
    Document   : EditProfile
    Created on : Dec 7, 2026, 7:28:36 PM
    Author     : Asus
--%>

<%@page import="com.mycompany.findit.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
        
        
        
        <%User u = (User) request.getAttribute("user");%>
        <h2>Update Profile</h2>
        <form action="UpdateProfileServlet" method="post" >

            <input type="hidden" name="id" value="<%=u.getid()%>">
            
            Username:<br><input type="text" name="username" value="<%=u.getusername()%>"><br><br>
            Email:<br><input type="text" name="email" value="<%=u.getemail()%>"><br><br><!-- comment -->
            Password:<br><input type="text" name="password" value="<%=u.getpassword()%>"><br><br><!-- comment -->
            Confirm Password:<br><input type="text" name="confirmpassword" value="<%=u.getconfirmpassword()%>"><br><br>
            Mobile:<br><input type="text" name="mobileno" value="<%=u.getmobileno()%>"><br><br>           
            Address:<br><input type="text" name="address" value="<%=u.getaddress()%>"><br><br>           
            <input type="submit" value="Update Profile"></form>

    
    </body>
</html>
