
<%@page import="java.util.List"%>
<%@page import="com.mycompany.findit.LostItem"%>
<%@page import="com.mycompany.findit.LostItemDAO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>All Lost Items | FindIt</title>
        <link rel="stylesheet" href="css/itemAll.css">
    </head>

    <body>
      
        <%
            LostItemDAO dao = new LostItemDAO();
            List<LostItem> list = dao.getItemAll();
        %>

      
        <header class="site-header">
            <h1>FindIt – Lost and Found Management Portal</h1>
            <ul class="nav-links">
                <li><a href="aboutus.html">About Us</a></li>
                <li><a href="contact.html">Contact</a></li>
                <li><a href="login.html">Login</a></li>
                <li><a href="userReg.html">Register</a></li>
                <li><a href="itemsAll.jsp">Registered Item</a></li>
                <li><a href="itemAll.jsp">Back</a></li>
            </ul>
        </header>
        
        <main class="container">
            <div class="toolbar">
                <div>
                    <h2>All Lost Items</h2>
                    <div class="count"><%= list.size() %> item(s) reported</div>
                </div>
            </div>

            
            <div class="item-grid">

                <% for (LostItem l : list) { %>

                <article class="item-card">

                 
                    <div class="item-media">
                        <img src="uploads/<%= l.getfile() %>" alt="item photo">
                        <span class="item-id">ID #<%= l.getitem_id() %></span>
                    </div>

                    <div class="item-body">
                     
                        <h3 class="item-name"><%= l.getitemname() %></h3>

                       
                        <div class="item-row">
                            <p class="item-meta">
                                <span><%= l.getlostloc() %></span>
                            </p>
                            
                            
                            
                            <a class="btn-msg" href="SendMsg.jsp?item_id=<%= l.getitem_id() %>&id=<%=l.getid()%>&username=<%=l.getusername()%>">Send Msg</a>
                        </div>

                      
                        <p class="item-meta">
                            <span><%= l.getlostdate() %></span>
                        </p>
                    </div>
                </article>

                <% } %>

            </div>
        </main>

        <footer class="footer">
            <p><strong>Developed By :</strong> JK Intern Om U Jamkhute</p>
        </footer>
    </body>
</html>