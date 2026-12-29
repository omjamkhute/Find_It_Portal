 <%-- 
    Document   : lostitem
    Created on : Dec 2, 2026, 7:08:44 PM
    Author     : Asus
--%>

<%@page import="com.mycompany.findit.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    String username = request.getParameter("username");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lost Item Report</title>
        <link rel="stylesheet" href="css/lostitem.css">
    </head>
    <body>
        <h1>FindIt – Lost and Found Management Portal</h1>
        <ul>
            <li><a href="HomePage.html">Home</a></li>
            <li><a href="contact.html">Contact</a></li>
            <li><a href="userReg.html">Register</a></li>
            <li><a href="aboutus.html">About Us</a></li>
            <li><a href="itemsAll.jsp">Registered Item</a></li>
            
            <li><a href="login.html">Login</a></li>

        </ul>
        <form action="LostItemServlet" method="POST"
              enctype="multipart/form-data">

            <table border="0">
                <thead>
                    <tr>
                        <th colspan="2" align="center">Lost Item Registration</th>
                    </tr>

                </thead>
                <tbody>
                    <tr>
                        <td><label for="id">User Id:</label></td>
                        <td><input type="number" id="id" name="id" value="<%=id %>"/></td>
                    </tr>
                     <tr>
                        <td><label for="id">User Name:</label></td>
                        <td><input type="text" id="username" name="username" value="<%=username %>"/></td>
                    </tr>
                    <tr>
                        <td><label for="itemname">Item Name:</label></td>
                        <td><input type="text" id="itemname" name="itemname"/></td>
                    </tr>
                    <tr>
                        <td><label for="category">Category :</label></td>
                        <td>
                            <select id="itemtype" name="itemtype">
                                <option value="">Select</option>
                                <option value="Electronic">Electronic</option>
                                <option value="Plastic">Plastic</option>
                                <option value="Metal">Metal</option>
                                <option value="Wooden">Wooden</option>
                                <option value="Leather">Leather</option>
                                <option value="Cloths">Cloths</option>
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td><label for="description">Description :</label></td>
                        <td> <textarea name="description" rows="4" cols="50">
                            </textarea></td>
                    </tr>
                    <tr>
                        <td><label for="lostloc">Lost Location :</label></td>
                        <td> <input type="text" id="lostloc" name="lostloc"/></td>
                    </tr>
                    <tr>
                        <td>  <label for="lostdate">Lost Date :</label></td>
                        <td> <input type="text" id="lostdate" name="lostdate"/></td>
                    </tr>
                    <tr>
                        <td>  <label for="number">Contact Number :</label></td>
                        <td> <input type="text" id="number" name="number"/></td>
                    </tr>
                    <tr>
                        <td><label for="uploadfile">Upload File</label></td>
                        <td> <input type="file" name="file" /></td>
                    </tr>
                    <tr>
                        <td colspan="2" align="center">
                            <input id="button" type="submit" value="Complaint">
                    </tr>
                    <tr>
                       
                     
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

