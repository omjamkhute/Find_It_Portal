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

/**
 *
 * @author Asus
 */
@WebServlet(name = "userservlet", urlPatterns = {"/userservlet"})
public class userservlet extends HttpServlet {

    /**
     *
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
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet registerServlet</title>");
            out.println("</head>");
            out.println("<body>");

            String username = request.getParameter("username");
            String email = request.getParameter("email");

            String password = request.getParameter("password");
            String confirmpassword = request.getParameter("confirmpassword");
            String mobileno = request.getParameter("mobileno");
            String address = request.getParameter("address");

            User user = new User();
            user.setusername(username);
            user.setemail(email);
            user.setpassword(password);
            user.setconfirmpassword(confirmpassword);
            user.setmobileno(mobileno);
            user.setaddress(address);

            UserDAO dao = new UserDAO();

//            boolean status = dao.saveUser(user);
//            if (status) {
//                request.setAttribute("msg", "Registration Successfull");
//                request.getRequestDispatcher("/userRegister.jsp").forward(request, response);
//            } else {
//                out.println("Registration Fail");
//            }
            boolean status = dao.saveUser(user);

            if (status) {
                request.setAttribute("msg", "Registration Successful");

                request.getRequestDispatcher("/login.html")
                        .forward(request, response);
            } else {
                request.setAttribute("msg", "Registration Failed");

                request.getRequestDispatcher("/userReg.html")
                        .forward(request, response);
            }
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
