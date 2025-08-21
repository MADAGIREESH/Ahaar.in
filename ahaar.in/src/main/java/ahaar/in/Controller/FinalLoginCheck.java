package ahaar.in.Controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/finalLogin")
public class FinalLoginCheck extends HttpServlet { 
	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		
		String email = (String)session.getAttribute("email"); //these are coming from the first page login
		String password = (String)session.getAttribute("password");
		
		
		if(email!= null && password!= null) {
			
			RequestDispatcher re = req.getRequestDispatcher("checkout.jsp"); //draw back is that when i login it will goes to first resturent page
			re.forward(req, resp);
			
		}
		else {
			RequestDispatcher re = req.getRequestDispatcher("login.html");
			re.forward(req, resp);
			
		}
		
		
	}
	
	

}
