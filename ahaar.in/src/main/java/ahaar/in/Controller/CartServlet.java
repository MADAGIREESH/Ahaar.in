package ahaar.in.Controller;

import java.io.IOException;

import ahaar.in.DAOimpl.MenuImpl;
import ahaar.in.Models.Cart;
import ahaar.in.Models.CartItem;
import ahaar.in.Models.MenuPojo;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cartServlet")
public class CartServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("Cart");//this is just cart this give the null because we cannot set any session that's way it gives the null
		
		Integer currentRestaurentId =(Integer)session.getAttribute("restaurentId"); // this is just sample it gives the null
		int newRestaurentId = Integer.parseInt(req.getParameter("restaurentId")); // this is from the menu.jsp we send the restaurentid
		
		
		
		if(cart== null || currentRestaurentId!=newRestaurentId) {  //this condition for new use click the addto cart button it sends the restaurentid and some details are there in the menu.jsp
//			 this is empty cart
			cart = new Cart();
			session.setAttribute("Cart", cart);
			session.setAttribute("restaurentId", newRestaurentId);
		}
		
		
		
		String action = req.getParameter("action");
		
		if(action.equals("add")) {
			addItemToCart(req,cart);
		}
		else if(action.equals("update")) {
			updateItemToCart(req,cart);
			
		}
		else if(action.equals("delete")) {
			deleteItemToCart(req,cart);
			
		}
		
		// updated cart
		 session.setAttribute("Cart", cart); //this is the filled cart comes from the cart.java all values stored in the map
		
		res.sendRedirect("cart.jsp"); //this will go to the cart jsp first it goes to the browser page and it will generate new req and response
		
	}
	
	private void addItemToCart(HttpServletRequest req, Cart cart) { // this for fetching the detailes name and price
		
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		MenuImpl menu= new MenuImpl();
		MenuPojo menuItem = menu.getMenu(menuId); //select query it will give the object
		
		System.out.println(menuItem); // there to string is useful // printed 
		
		if(menuItem!=null) {// normally it cannot null why because if menu is not there in the database then how it show it the menus in that restaurent
			
			CartItem cartItemPojo = new CartItem(menuItem.getMenuId(),menuItem.getItemName(),menuItem.getPrice(),quantity,menuItem.getImagePath());
			
			cart.addItem(cartItemPojo);
			
			
		}
	}
	
//	these are comes from the cart.jsp after adding the item then only user can update are delete
		private void deleteItemToCart(HttpServletRequest req, Cart cart) {
	        int menuId = Integer.parseInt(req.getParameter("menuId"));
	        cart.deleteItem(menuId);
	    }

	    private void updateItemToCart(HttpServletRequest req, Cart cart) {
	        int menuId = Integer.parseInt(req.getParameter("menuId"));
	        int quantity = Integer.parseInt(req.getParameter("quantity"));
	        cart.updateItem(menuId, quantity);
	    }
		
		

}
