/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.findit;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 *
 * @author Asus
 */
@WebServlet(name = "UpdateOwnItemServlet", urlPatterns = {"/UpdateOwnItemServlet"})
public class UpdateOwnItemServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        LostItem lostitem = new LostItem();
        lostitem.setitem_id(Integer.parseInt(request.getParameter("item_id")));
        lostitem.setitemname(request.getParameter("itemname"));
        lostitem.setitemtype(request.getParameter("itemtype"));
        lostitem.setdescription(request.getParameter("description"));
        lostitem.setlostloc(request.getParameter("lostloc"));
        lostitem.setlostdate(request.getParameter("lostdate"));
        lostitem.setnumber(request.getParameter("number"));

        LostItemDAO dao = new LostItemDAO();
        dao.updateLostItem(lostitem);

        // get owner id, then reload all items of that user
        LostItem saved = dao.getLostItemId(lostitem.getitem_id());
        List<LostItem> list = dao.getItemByUserId(saved.getid());

        request.setAttribute("lostitem", list);
        
        request.setAttribute("username", request.getSession().getAttribute("username"));
        request.getRequestDispatcher("lostitemData.jsp").forward(request, response);
    }

//        try (PrintWriter out = response.getWriter()) {
//            /* TODO output your page here. You may use following sample code. */
//            out.println("<!DOCTYPE html>");
//            out.println("<html>");
//            out.println("<head>");
//            out.println("<title>Servlet UpdateOwnItemServlet</title>");
//            out.println("</head>");
//            out.println("<body>");
//
//LostItem lostitem = new LostItem();
//
//        lostitem.setitem_id(Integer.parseInt(request.getParameter("item_id")));
//        lostitem.setitemname(request.getParameter("itemname"));
//        lostitem.setitemtype(request.getParameter("itemtype"));
//        lostitem.setdescription(request.getParameter("description"));
//        lostitem.setlostloc(request.getParameter("lostloc"));
//        lostitem.setlostdate(request.getParameter("lostdate"));
//        lostitem.setnumber(request.getParameter("number"));
//
//        LostItemDAO dao = new LostItemDAO();
//        dao.updateLostItem(lostitem);
//
//        request.setAttribute("lostitem", lostitem);
//        request.getRequestDispatcher("lostitemData.jsp").forward(request, response);
//    
//
//            out.println("<h1>Servlet UpdateOwnItemServlet at " + request.getContextPath() + "</h1>");
//            out.println("</body>");
//            out.println("</html>");
//        }
//    }
   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

  
}


