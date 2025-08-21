package ahaar.in.Controller;

import java.io.IOException;
import java.util.List;

import ahaar.in.DAOimpl.MenuImpl;
import ahaar.in.Models.MenuPojo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menuServlet")
public class MenuServlet extends HttpServlet {
	


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int id = Integer.parseInt(request.getParameter("id"));
	    String restaurentName = request.getParameter("name");
	    MenuImpl menu = new MenuImpl();
	    List<MenuPojo> list = menu.getAllMenuByResturent(id);
	    
	    request.setAttribute("menuList", list);
	    request.setAttribute("restaurentName", restaurentName);
	    
	    RequestDispatcher re = request.getRequestDispatcher("menu.jsp");
	    re.forward(request, response);
	    

		
	}

}
