<%-- 
    Document   : lostitemData
    Created on : Dec 3, 2026, 6:18:31 PM
    Author     : Asus
--%>

<%@page import="java.util.List"%>
<%@page import="com.mycompany.findit.LostItem"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title> User Log  Page</title>
        <link rel="stylesheet" href="css/lostitemData.css"/>
    </head>


    <body>


        <%
            List<LostItem> list
                    = (List<LostItem>) request.getAttribute("lostitem");
        %>


        <%
            Object uname = request.getAttribute("username");
            if (uname != null) {
                session.setAttribute("username", uname);
            } else {
                uname = session.getAttribute("username");
            }
        %>
        <h1>FindIt – Lost and Found Management Portal</h1>

        <div>
            <ul class="navbar">
                <li><a href="HomePage.html">Home</a></li>
                <li><a href="contact.html">Contact</a></li>
                <li><a href="login.html">Login</a></li>
                <li><a href="userReg.html">Register</a></li>
                <li><a href="itemsAll.jsp">Registered Item</a></li>
            </ul>
        </div>
        <div class="container"> 

            <h1 id="nameid">Name : <%= uname%>
                <% if (list != null && !list.isEmpty()) {%> | Id : <%= list.get(0).getid()%> <% } %>
            </h1>



            <table class="lost-table">
                <thead>
                    <tr>
                        <th>Lost Item ID</th>
                        <th>Item Name</th>
                        <th>Item Type</th>
                        <th>Description</th>
                        <th>Lost Location</th>
                        <th>Lost Date</th>
                        <th>Image</th>
                        <th>Action</th>
                    </tr>
                </thead>

                <tbody>
                    <% if (list != null && !list.isEmpty()) { %>

                    <% for (LostItem l : list) {%>
                    <tr>
                        <td><%=l.getitem_id()%></td>
                        <td><%=l.getitemname()%></td>
                        <td><%=l.getitemtype()%></td>
                        <td><%=l.getdescription()%></td>
                        <td><%=l.getlostloc()%></td>
                        <td><%=l.getlostdate()%></td>
                        <td>
                            <img src="uploads/<%=l.getfile()%>" width="55" height="55">
                        </td>
                        <td>
                            <a href="DeleteOwnItemServlet?item_id=<%=l.getitem_id()%>&id=<%=l.getid()%>"
                               onclick="return confirm('Are you sure you want to delete this item?')">
                                Delete
                            </a>

                            |

                            <a href="EditOwnItemServlet?item_id=<%=l.getitem_id()%>">
                                Update
                            </a>



                    </tr>
                    <% }%>

                    <% } else { %>

                    <% }%>
                </tbody>
            </table>
        </div>
        <footer class="footer">
            <div class="footer-content">
                <p><strong>Developed By :</strong> JK Intern Om U Jamkhute</p>
            </div>
        </footer>

    </body>
</html>
