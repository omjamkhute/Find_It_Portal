<%-- 
    Document   : SendMsg
    Created on : Dec 10, 2026, 6:08:14 PM
    Author     : Asus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    int item_id = Integer.parseInt(request.getParameter("item_id"));
     int id = Integer.parseInt(request.getParameter("id"));
     String username = request.getParameter("username");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Msg Page</title>
        <link rel="stylesheet" href="css/SendMsg.css">
    </head>
    
     <body>

        <h1>FindIt – Lost and Found Management Portal</h1>

        <h1>Send Message to Claim Item</h1>
        <ul>
            <li><a href="HomePage.html">Home</a></li>
            <li><a href="login.html">Login</a></li>
            <li><a href="userReg.html">Register</a></li>
            <li><a href="itemsAll.jsp">Registered Item</a></li>
           
            <li><a href="lostitem.jsp">Lost Item</a></li>
            <li><a href="aboutus.html">About Us</a></li>
             <li><a href="HomePage.html">Back</a></li>

        </ul>
        

        <form action="SendMessageServlet" method="POST">
            <table border="0">
                <thead>
                    <tr>
                        <th colspan="2" align="center">Claim Item</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>User Name :</td>
                        <td><input type="text" name="username" value="<%=username%>" /></td>
                    </tr>
                    <tr>
                        <td>Item Id :</td>
                        <td><input type="text" name="item_id" value="<%=item_id%>" /></td>
                    </tr>
                    <tr>
                        <td>User Id :</td>
                        <td><input type="text" name="id" value="<%=id %>" /></td>
                    </tr>
                    
                    <tr>
                        <td>Item Name :</td>
                        <td><input type="text" name="itemname" value="" /></td>
                    </tr>
                    <tr>
                        <td>Mobile No :</td>
                        <td><input type="text" name="mobile" value="" /></td>
                    </tr>
                    <tr>
                        <td>Message :</td>
                        <td><textarea name="msg" rows="4" cols="20">
                            </textarea></td>
                    </tr>
                    <tr>
                        <td colspan="2" align="center">
                            <input id="button" type="submit" value="Send">




                    </tr>
                </tbody>
            </table>
        </form>

        <footer class="footer">
            <div class="footer-content">
                <p><strong>Developed By :</strong> JK Intern Om U Jamkhute</p>

            </div>
        </footer>
    </body>
</html>
