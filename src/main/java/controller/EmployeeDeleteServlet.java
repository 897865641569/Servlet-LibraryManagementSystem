package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Authenticator.RequestorType;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.dao.EmployeeDAO;
import com.dao.EmployeeDAOImpl;


@WebServlet("/EmployeeDeleteServlet")
public class EmployeeDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public EmployeeDeleteServlet() {
        super();
      
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		int UniqId=Integer.parseInt(request.getParameter("UniqId"));
		EmployeeDAO dao=new EmployeeDAOImpl();
		int cnt = dao.deleteEmployee(UniqId);
		if(cnt>0) {
			out.print("<h1>Employee Data Deleted Succefully</h1>");
			RequestDispatcher rd =request.getRequestDispatcher("/ReadEmployeeServlet");
			rd.include(request, response);
			
		}
		else {
			 out.print("<h1>Fail to Delete</h1>");
		}
		
		
	}

}
