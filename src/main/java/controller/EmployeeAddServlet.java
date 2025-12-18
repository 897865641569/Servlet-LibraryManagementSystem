package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.EmployeeDAO;
import com.dao.EmployeeDAOImpl;
import com.model.Employee;


@WebServlet("/EmployeeAddServlet")
public class EmployeeAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EmployeeDAO dao;
       
   
    public EmployeeAddServlet() {
        super();
        dao=new EmployeeDAOImpl();
        
      
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		int UniqId=Integer.parseInt(request.getParameter("UniqId"));
		String Name=request.getParameter("Name");
		String Dept=request.getParameter("Dept");
		double Salary=Double.parseDouble(request.getParameter("Salary"));
		
		Employee employee=new Employee(UniqId,Name,Dept,Salary);
		int cnt=dao.saveEmployee(employee);
		if(cnt>0) {
			out.print("<h1>Success</h1>");
			RequestDispatcher rd=request.getRequestDispatcher("/ReadEmployeeServlet");
			rd.include(request, response);
			
		}else
			out.print("<h1>Fail to Add </h2>");
		;
				
	}

}
