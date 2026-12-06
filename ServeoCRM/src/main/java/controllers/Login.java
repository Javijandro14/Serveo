package controllers;

import Models.User;
import dao.DaoUser;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "Login", urlPatterns = {"/Login"})
public class Login extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //response.setContentType("text/html;charset=UTF-8");
        //RequestDispatcher vista = request.getRequestDispatcher("../ServeoCRM");
        //vista.forward(request, response);        
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //We Could put conditions if the user had already logged in parameter
        RequestDispatcher vista = request.getRequestDispatcher("/");
        vista.forward(request, response);
        //processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action"),item=request.getParameter("item");
        //item = request.getParameter("item");
        String path = request.getParameter("path"), controller = "Login";
        //processRequest(request, response);
        DaoUser daoUser = new DaoUser();
        User user = new User();
        if (item.equals("login")) {
            path = "Home/ITSupport/Users.jsp";
            //path = "Home/Login/Login.jsp";
            //controller = "Login";
            controller = "ITSupport";
        }
        switch (item) {
            case "access" -> {
                user.setName(request.getParameter("username"));
                user.setPassword(request.getParameter("password"));
                daoUser.login(user);
                user.setRole("Employee");
                if (user.getRole().equals("Admin")) {
                    path = "Home/Admin/AdminHome.jsp";
                    controller = "Admin";
                }
                if (user.getRole().equals("Customer")) {
                    path = "Home/Customer/CustomerHome.jsp";
                    controller = "Customer";
                }
                if (user.getRole().equals("Employee")) {
                    path = "Home/Employee/EmployeeHome.jsp";
                    controller = "Employee";
                }
                if (user.getRole().equals("ITSupport")) {
                    path = "Home/ITSupport/ITHome.jsp";
                    controller = "ITSupport";
                }
            }
            case "reset" -> {
                break;
            }
        }
        request.setAttribute("path", path);
        request.setAttribute("item", item);
        request.setAttribute("controller", controller);
        //Get the RBAC in the controller
        request.setAttribute("user", user);
        //request.setAttribute("role", path);
        RequestDispatcher vista = request.getRequestDispatcher(path);
        vista.forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
