package controller;

import com.dao.EmployeeDAO;
import com.dao.EmployeeDAOImpl;
import com.model.Employee;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeUpdateForm")
public class EmployeeUpdateForm extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDAO dao;

    @Override
    public void init() throws ServletException {
        super.init();
        dao = new EmployeeDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("id"));

		 

		Employee employee = dao.findEmployeeById(id);

		out.print("<html>");
	    out.print("<head>");
	    out.print("<title>Update Account</title>");
	    out.print("<style>"
	            + "body{ font-family: Arial; background:#f2f2f2; padding:40px; }"
	            + ".form-container{ width:350px; margin:auto; background:white; padding:25px; border-radius:10px; "
	            + "box-shadow:0px 0px 10px gray; }"
	            + "input[type=text]{ width:100%; padding:10px; margin:10px 0; border:1px solid #ccc;"
	            + "border-radius:5px; font-size:16px; }"
	            + "input[type=submit]{ width:100%; padding:10px; background:#28a745; color:white; font-size:18px; "
	            + "border:none; border-radius:5px; cursor:pointer; }"
	            + "input[type=submit]:hover{ background:#218838; }"
	            + "</style>");
	    out.print("</head>");

	    out.print("<body>");
	    out.print("<div class='form-container'>");

	    out.print("<h2>Update Employee</h2>");

	    out.print("<form action='EmployeeUpdateServlet' method='get'>");

	    out.print("<input type='text' name='UniqId' value='" + employee.getUniqId() + "' readonly>");
	    out.print("<input type='text' name='Name' value='" + employee.getName() + "'>");
	    out.print("<input type='text' name='Dept' value='" +employee.getDept()+ "'>");
	    out.print("<input type='text' name='Balance' value='" + employee.getSalary()+ "'>");

	    out.print("<input type='submit' value='UPDATE'>");
	    out.print("</form>");

	    out.print("</div>");
	    out.print("</body>");
	    out.print("</html>");
    }
}
