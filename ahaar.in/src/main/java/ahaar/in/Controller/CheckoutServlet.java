package ahaar.in.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;

import ahaar.in.DAO.OrdersDAO;
import ahaar.in.DAOimpl.OrderItemImpl;
import ahaar.in.DAOimpl.OrdersImpl;
import ahaar.in.Models.Cart;
import ahaar.in.Models.CartItem;
import ahaar.in.Models.OrderItemPojo;
import ahaar.in.Models.OrdersPojo;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkoutServlet")

public class CheckoutServlet extends HttpServlet{
	
	private OrdersDAO orderDAOImpl;
	
	@Override
	public void init() throws ServletException {
		
		orderDAOImpl= new OrdersImpl();
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		 HttpSession session = req.getSession();

	        Integer userId = (Integer) session.getAttribute("userid");
	        Integer restaurentId = (Integer) session.getAttribute("restaurentId");
	        Double grandTotal = (Double) session.getAttribute("grandTotal");
	        Cart cart = (Cart) session.getAttribute("Cart");

	        String address = req.getParameter("address");
	        String paymentMode = req.getParameter("paymentMethod");

	        System.out.println("CheckoutServlet Triggered");
	        System.out.println("UserId: " + userId);
	        System.out.println("RestaurentId: " + restaurentId);
	        System.out.println("GrandTotal: " + grandTotal);
	        System.out.println("Address: " + address);
	        System.out.println("PaymentMode: " + paymentMode);

	        if (userId == null || cart == null || cart.getItems().isEmpty()) {
	            System.out.println("Cart is empty or user not logged in");
	            resp.sendRedirect("viewAllrestaurents");
	            return;
	        }
	        else {

	        // Create the order object
	        OrdersPojo order = new OrdersPojo();
	        order.setUserId(userId);
	        order.setRestaurentId(restaurentId);
	        order.setTotalAmount(grandTotal);
	        order.setStatus("Pending");
	        order.setPaymentMode(paymentMode);
	        order.setAddress(address);

	        OrdersImpl ordersDAO = new OrdersImpl();
	        
	        int orderId = ordersDAO.addorder(order);
			
			for(CartItem item:cart.getItems().values()) {
				int itemId = item.getMenuId();
				int quantity= item.getQuantity();
				float price = item.getPrice();
				OrderItemPojo orderItemPojo = new OrderItemPojo(orderId,itemId,quantity,price);
				
				OrderItemImpl orderItem = new OrderItemImpl();
				
				orderItem.addOrderItem(orderItemPojo);				
//				PrintWriter out = resp.getWriter();
				
				resp.sendRedirect("FinalPage.html");
			}
				
			}					
		}
		
		
		
	}
