package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Employee;
import respository.EmployeeDAO;

/**
 * Servlet implementation class ListEmployee
 */
@WebServlet("/listEmployee")
public class listEmployee extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public listEmployee() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    		throws ServletException, IOException {
    		
    	EmployeeDAO repo = new EmployeeDAO();
    		List<Employee> employees = new ArrayList<Employee>();

    		
    		
    		try {
				employees = repo.listEmployee();
				request.setAttribute("employees", employees);
	    		// if (employees != null) {
	    		// response.sendRedirect(request.getContextPath() + "/ListEmployee");
	    		// } else {
	    		// request.getRequestDispatcher("addEmployee.jsp").forward(request, response);
	    		// }
	    		request.getRequestDispatcher("/list.jsp").forward(request, response);
	    		//return;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
//				request.getRequestDispatcher("/list.jsp").forward(request, response);
//	    		return;
			}
    		
    		}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
