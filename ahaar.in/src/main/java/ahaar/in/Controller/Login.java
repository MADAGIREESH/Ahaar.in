package ahaar.in.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/login")
public class Login extends HttpServlet {
	
	private static final String URL = "jdbc:mysql://localhost:3306/ahaar";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "Gireesh@897838";
	private static final String SELECT = "SELECT * FROM `user` WHERE `Email`= ?";
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	    String email = request.getParameter("email");
	    String password = request.getParameter("password");
	    
	    HttpSession session = request.getSession();
	    
	    session.setAttribute("email", email);
	    session.setAttribute("password", password);

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

	        PreparedStatement pmt = con.prepareStatement(SELECT);
	        pmt.setString(1, email);

	        ResultSet set = pmt.executeQuery();
	        
	        response.setContentType("text/html");
	        
	        PrintWriter out = response.getWriter();

	        if (set.next()) {
	        	
	        	int userid = set.getInt("UserId");
	        	String UserName = set.getString("UserName");
	            String Password = set.getString("password");

	            if (Password.equals(password)) {
	            	
	            	session.setAttribute("userid", userid);
	                RequestDispatcher re = request.getRequestDispatcher("viewAllrestaurents");
	                re.forward(request, response);
	                
	            } 
	            
	            else {
	                out.println("<h3 style='color:red;'>Username or password is incorrect</h3>");
	                RequestDispatcher rd = request.getRequestDispatcher("login.html");
	                rd.include(request, response);
	            }

	        } 
	        
	        else {
	            out.println("<h3 style='color:red;'>Your login failed ?</h3>");
	            out.println("Please SignUp");
	            RequestDispatcher rd = request.getRequestDispatcher("signup.html");
	            rd.include(request, response);
	        }

	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	}


}
