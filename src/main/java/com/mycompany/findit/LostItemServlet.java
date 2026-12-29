//
// old code
//
//
package com.mycompany.findit;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import static java.lang.System.out;

@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 10 * 1024 * 1024,
        maxRequestSize = 15 * 1024 * 1024
)

@WebServlet(name = "LostItemServlet", urlPatterns = {"/LostItemServlet"})

public class LostItemServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("login.html");
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String itemname = request.getParameter("itemname");
        String itemtype = request.getParameter("itemtype");
        String description = request.getParameter("description");
        String lostloc = request.getParameter("lostloc");
        String lostdate = request.getParameter("lostdate");
        String number = request.getParameter("number");
        String username = request.getParameter("username");
        int id = Integer.parseInt(request.getParameter("id"));

        Part part = request.getPart("file");
        String filename = part.getSubmittedFileName();

        if (filename != null && !filename.isEmpty()) {

            String uploadPath = getServletContext().getRealPath("")
                    + File.separator + "uploads";

            File uploadDir = new File(uploadPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            part.write(uploadPath + File.separator + filename);
        }

        LostItem lostitem = new LostItem();

        lostitem.setid(id);
        lostitem.setitemname(itemname);
        lostitem.setitemtype(itemtype);
        lostitem.setdescription(description);
        lostitem.setlostloc(lostloc);
        lostitem.setlostdate(lostdate);
        lostitem.setnumber(number);
        lostitem.setfile(filename);
        lostitem.setusername(username);

        LostItemDAO dao = new LostItemDAO();
        boolean status = dao.saveLostItem(lostitem);

                if (status) {
            // Fetch the user details so userLogin.jsp has the 'user' object
            UserDAO userDao = new UserDAO();
            User user = userDao.getUserById(id); // Replace with your actual DAO method name

            request.setAttribute("user", user);
            request.setAttribute("msg", "Lost Item Report Registered Successfully");

            request.getRequestDispatcher("userLogin.jsp")
                    .forward(request, response);

        } else {
            response.sendRedirect("lostitem.jsp?id=" + id + "&username=" + username);
        }
    }
        
//old working
//            
//        if (status) {
//
//            request.setAttribute("msg",
//                    "Lost Item Report Registered Successfully");
//
//            request.getRequestDispatcher("userLogin.jsp")
//                    .forward(request, response);
//
//        } else {
//            response.sendRedirect("lostitem.jsp?id=" + id);
//
//        }
//    }

    @Override
    public String getServletInfo() {
        return "Lost Item Registration Servlet";
    }
}
