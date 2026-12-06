package controllers;

import Models.User;
import Models.Customer;
import Models.Employee;
import Models.Ingredient;
import Models.Supplier;
import Models.Supplies;
import dao.DaoCustomer;
import dao.DaoEmployee;
import dao.DaoIngredient;
import dao.DaoSupplier;
import dao.DaoSupplies;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "Employee", urlPatterns = {"/Employee"})
public class Employees extends HttpServlet {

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
        String path = request.getParameter("path"), controller = "Login";
        //processRequest(request, response);
        DaoCustomer daoCustomer = new DaoCustomer();
        DaoEmployee daoEmployee = new DaoEmployee();
        DaoIngredient daoIngredient = new DaoIngredient();
        DaoSupplier daoSupplier = new DaoSupplier();
        DaoSupplies daoSupplies = new DaoSupplies();
        User user = new User();
        Customer customer;
        Employee employee;
        Ingredient ingredient;
        Supplier supplier;
        Supplies supplies;

        switch (item) {
            // CRUD for Customer
            case "customer" -> {
                if (action.equals("create")) {
                    customer = new Customer();
                    customer.setIdUser(Integer.parseInt(request.getParameter("")));
                    customer.setFirstName(request.getParameter(""));
                    customer.setLastName(request.getParameter(""));
                    daoCustomer.createCustomer(customer);
                }
                if (action.equals("update")) {
                    customer = new Customer();
                    customer.setIdCustomer(Integer.parseInt(request.getParameter("")));
                    customer.setIdUser(Integer.parseInt(request.getParameter("")));
                    customer.setFirstName(request.getParameter(""));
                    customer.setLastName(request.getParameter(""));
                    daoCustomer.updateCustomer(customer);
                }
                if (action.equals("delete")) {
                    customer = new Customer();
                    customer.setIdCustomer(Integer.parseInt(request.getParameter("")));
                    customer.setIdUser(Integer.parseInt(request.getParameter("")));
                    daoCustomer.deleteCustomer(customer);
                }
                path = "Home/Employee/Customers.jsp";
                controller = "Employee";
                request.setAttribute("lstCustomer", daoCustomer.listCustomer());
            }
            
            // CRUD for Employee
            case "employee" -> {
                if (action.equals("create")) {
                    employee = new Employee();
                    employee.setIdUser(Integer.parseInt(request.getParameter("")));
                    employee.setFirstName(request.getParameter(""));
                    employee.setLastName(request.getParameter(""));
                    employee.setPosition(request.getParameter(""));
                    employee.setHourRate(Double.parseDouble(request.getParameter("")));
                    employee.setStatus(request.getParameter(""));
                    employee.setHireDate(action);
                    daoEmployee.createEmployee(employee);
                }
                if (action.equals("update")) {
                    employee = new Employee();
                    employee.setIdEmployee(Integer.parseInt(request.getParameter("")));
                    employee.setIdUser(Integer.parseInt(request.getParameter("")));
                    employee.setFirstName(request.getParameter(""));
                    employee.setLastName(request.getParameter(""));
                    employee.setPosition(request.getParameter(""));
                    employee.setHourRate(Double.parseDouble(request.getParameter("")));
                    employee.setStatus(request.getParameter(""));
                    daoEmployee.updateEmployee(employee);
                }
                if (action.equals("delete")) {
                    employee = new Employee();
                    employee.setIdEmployee(Integer.parseInt(request.getParameter("")));
                    employee.setIdUser(Integer.parseInt(request.getParameter("")));
                    daoEmployee.deleteEmployee(employee);
                    
                }
                path = "Home/Employee/Employees.jsp";
                controller = "Employee";
                request.setAttribute("lstEmployee", daoEmployee.listEmployee());
            }
            
            //CRUD for Ingredient
            case "ingredient" -> {
                if (action.equals("create")) {
                    ingredient = new Ingredient();
                    ingredient.setIdSupplier(Integer.parseInt(request.getParameter("")));
                    ingredient.setName(request.getParameter(""));
                    ingredient.setQuantity(Integer.parseInt(request.getParameter("")));
                    ingredient.setUnit(request.getParameter(""));
                    daoIngredient.createIngredient(ingredient);
                }
                if (action.equals("update")) {
                    ingredient = new Ingredient();
                    ingredient.setIdIngredient(Integer.parseInt(request.getParameter("")));
                    ingredient.setIdSupplier(Integer.parseInt(request.getParameter("")));
                    ingredient.setName(request.getParameter(""));
                    ingredient.setQuantity(Integer.parseInt(request.getParameter("")));
                    ingredient.setUnit(request.getParameter(""));
                    daoIngredient.updateIngredient(ingredient);
                }
                if (action.equals("delete")) {
                    ingredient = new Ingredient();
                    ingredient.setIdIngredient(Integer.parseInt(request.getParameter("")));
                    ingredient.setIdSupplier(Integer.parseInt(request.getParameter("")));
                    daoIngredient.deleteIngredient(ingredient);
                }
                path = "Home/Employee/Ingredients.jsp";
                controller = "Employee";
                request.setAttribute("lstIngredient", daoIngredient.listIngredient());
            }

            //CRUD for Supplier
            case "supplier" -> {
                if (action.equals("create")) {
                    supplier = new Supplier();
                    supplier.setName(request.getParameter(""));
                    supplier.setPhone(request.getParameter(""));
                    supplier.setEmail(request.getParameter(""));
                    supplier.setDescription(request.getParameter(""));
                    daoSupplier.createSupplier(supplier);
                }
                if (action.equals("update")) {
                    supplier = new Supplier();
                    supplier.setIdSupplier(Integer.parseInt(request.getParameter("")));
                    supplier.setName(request.getParameter(""));
                    supplier.setPhone(request.getParameter(""));
                    supplier.setEmail(request.getParameter(""));
                    supplier.setDescription(request.getParameter(""));
                    daoSupplier.updateSupplier(supplier);
                }
                if (action.equals("delete")) {
                    supplier = new Supplier();
                    supplier.setIdSupplier(Integer.parseInt(request.getParameter("")));
                    daoSupplier.deleteSupplier(supplier);
                }
                path = "Home/Employee/Suppliers.jsp";
                controller = "Employee";
                request.setAttribute("lstSupplier", daoSupplier.listSupplier());
            }

            //CRUD for Supplies
            case "supplies" -> {
                if (action.equals("create")) {
                    supplies = new Supplies();
                    supplies.setIdSupplier(Integer.parseInt(request.getParameter("")));
                    supplies.setQuantity(Integer.parseInt(request.getParameter("")));
                    supplies.setName(request.getParameter(""));
                    supplies.setUnit(request.getParameter(""));
                    daoSupplies.createSupplies(supplies);
                }
                if (action.equals("update")) {
                    supplies = new Supplies();
                    supplies.setIdItem(Integer.parseInt(request.getParameter("")));
                    supplies.setIdSupplier(Integer.parseInt(request.getParameter("")));
                    supplies.setQuantity(Integer.parseInt(request.getParameter("")));
                    supplies.setName(request.getParameter(""));
                    supplies.setUnit(request.getParameter(""));
                    daoSupplies.updateSupplies(supplies);
                }
                if (action.equals("delete")) {
                    supplies = new Supplies();
                    supplies.setIdItem(Integer.parseInt(request.getParameter("")));
                    supplies.setIdSupplier(Integer.parseInt(request.getParameter("")));
                    daoSupplies.deleteSupplies(supplies);
                }
                path = "Home/Employee/Supplies.jsp";
                controller = "Employee";
                request.setAttribute("lstSupplies", daoSupplies.listSupplies());
            }
            default -> path = "Home/Employee/EmployeeHome.jsp";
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
