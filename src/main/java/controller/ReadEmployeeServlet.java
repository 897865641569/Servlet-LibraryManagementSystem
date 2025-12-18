package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.EmployeeDAO;
import com.dao.EmployeeDAOImpl;
import com.model.Employee;


@WebServlet("/ReadEmployeeServlet")
public class ReadEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public ReadEmployeeServlet() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		EmployeeDAO dao = new EmployeeDAOImpl();
		List<Employee> EmpList = dao.getAllEmployee();
	   out.print("<head>");
		out.print("<link rel='stylesheet' href='css/table.css'>");
		out.print("</head>");
		Iterator<Employee> itr = EmpList.iterator();

		out.print("<table border='1px solid black'>");
		out.print("<tr>");
		out.print("<th>UniqId </th>");
		out.print("<th>Name </th>");
		out.print("<th>Dept</th>");
		out.print("<th> Salary </th>");
		out.print("<th> DELETE </th>");
		out.print("<th> UPDATE </th>");
		out.print("</tr>");

		while (itr.hasNext()) {

			Employee employee = itr.next();
			out.print("<tr>");
			out.print("<td>" + employee.getUniqId() + "</td>");
			out.print("<td>" + employee.getName()+ "</td>");
			out.print("<td>" + employee.getDept() + "</td>");
			out.print("<td>" + employee.getSalary() + "</td>");
			
			
			out.print("<td>");
			out.print("<a href='EmployeeDeleteServlet?UniqId="+employee.getUniqId()+"'>"+"DELETE"+"</a>");
			out.print("</td>");
			out.print("<td>");
			out.print("<a href='EmployeeUpdateForm?id="+employee.getUniqId()+"'>"+"UPDATE"+"</a>");
			out.print("</td>");
			
			
			out.print("</tr>");

		}

		out.print("</table>");

	}

}
