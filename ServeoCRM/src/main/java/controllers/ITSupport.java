package controllers;

import Models.Permission;
import Models.Role;
import Models.User;
import dao.DaoPermission;
import dao.DaoRole;
import dao.DaoUser;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ITSupport", urlPatterns = {"/ITSupport"})
public class ITSupport extends HttpServlet {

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
        String action = request.getParameter("action"), item = request.getParameter("item");
        String path = request.getParameter("path"), controller = "ITSupport";
        //processRequest(request, response);
        DaoUser daoUser = new DaoUser();
        DaoPermission daoPermission = new DaoPermission();
        DaoRole daoRole = new DaoRole();
        Permission permission;
        User user;
        Role role;
        
        switch(item){
            // CRUD for Users
            case "user" -> {
                if (action.equals("create")) {
                    user = new User();
                    user.setIdRole(Integer.parseInt(request.getParameter("role")));
                    user.setName(request.getParameter("username"));
                    user.setEmail(request.getParameter("email"));
                    user.setPhone(request.getParameter("phone"));
                    user.setPassword(request.getParameter("password"));
                    daoUser.createUser(user);
                }
                if (action.equals("update")) {
                    user = new User();
                    user.setIdUser(Integer.parseInt(request.getParameter("id")));
                    user.setIdRole(Integer.parseInt(request.getParameter("role")));
                    user.setName(request.getParameter("username"));
                    user.setEmail(request.getParameter("email"));
                    user.setPhone(request.getParameter("phone"));
                    user.setPassword(request.getParameter("password"));
                    daoUser.updateUser(user);
                }
                if (action.equals("delete")) {
                    user = new User();
                    user.setIdUser(Integer.parseInt(request.getParameter("id")));
                    daoUser.deleteUser(user);
                }
                path = "Home/ITSupport/Users.jsp";
                controller = "ITSupport";
                request.setAttribute("lstUser", daoUser.listUser());
                request.setAttribute("lstRole", daoRole.listRole());
            }
            // CRUD for Roles
            case "role" -> {
                if (action.equals("create")) {
                    role = new Role();
                    role.setName(request.getParameter(""));
                    role.setDescription(request.getParameter(""));
                    daoRole.createRole(role);
                }
                if (action.equals("update")) {
                    role = new Role();
                    role.setIdRole(Integer.parseInt(request.getParameter("")));
                    role.setName(request.getParameter(""));
                    role.setDescription(request.getParameter(""));
                    daoRole.updateRole(role);
                }
                if (action.equals("delete")) {
                    role = new Role();
                    role.setIdRole(Integer.parseInt(request.getParameter("")));
                    daoRole.deleteRole(role);
                }
                path = "Home/ITSupport/Roles.jsp";
                controller = "ITSupport";
                request.setAttribute("lstRole", daoRole.listRole());
            }
            // CRUD for Permissions
            case "permission" -> {
                if (action.equals("create")) {
                    permission = new Permission();
                    permission.setName(request.getParameter(""));
                    permission.setDirectory(request.getParameter(""));
                    permission.setAction(request.getParameter(""));
                    daoPermission.createPermission(permission);
                }
                if (action.equals("update")) {
                    permission = new Permission();
                    permission.setIdPermission(Integer.parseInt(request.getParameter("")));
                    permission.setName(request.getParameter(""));
                    permission.setDirectory(request.getParameter(""));
                    permission.setAction(request.getParameter(""));
                    daoPermission.updatePermission(permission);
                }
                if (action.equals("delete")) {
                    permission = new Permission();
                    permission.setIdPermission(Integer.parseInt(request.getParameter("")));
                    daoPermission.deletePermission(permission);
                }
                path = "Home/ITSupport/Permissions.jsp";
                controller = "ITSupport";
                request.setAttribute("lstPermission", daoPermission.listPermission());
            }
            // CRUD for Permission & Role Manager
            case "prm" -> {
                if (action.equals("create")) {
                }
                if (action.equals("delete")) {
                }
                path = "Home/ITSupport/PermissionRoles.jsp";
                controller = "ITSupport";
                request.setAttribute("lstCustomer", daoPermission.listPermission());
                request.setAttribute("lstCustomer", daoRole.listRole());
            }
        }
        request.setAttribute("path", path);
        request.setAttribute("item", item);
        request.setAttribute("controller", controller);
        //Get the RBAC in the controller
        //request.setAttribute("user", user);
        //request.setAttribute("role", path);
        RequestDispatcher vista = request.getRequestDispatcher(path);
        vista.forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
