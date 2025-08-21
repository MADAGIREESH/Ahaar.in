<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="ahaar.in.Models.Cart" %>
<%@ page import="ahaar.in.Models.CartItem" %>
<%@ page import="java.util.Map, java.util.Set, java.util.Map.Entry"  %>
<%
    Cart cart = (Cart) session.getAttribute("Cart"); //they are comming from the cartservlet

	Integer restaurentId = (Integer) session.getAttribute("restaurentId"); //they are comming from the cartservlet


    if (cart == null || cart.getItems().isEmpty()) {
%>
    <h2 style="text-align:center;">Your cart is empty!</h2>
    <div style="text-align:center;"><a href="viewAllrestaurents">Go back to Menu</a></div>
<%
        return;
    }
    
%>

<!DOCTYPE html>
<html>
<head>
    <title>Your Cart</title>
    <style>
        body {
            font-family: "Segoe UI", Arial, sans-serif;
            margin: 0;
            padding: 0;
            /* Background color or gradient */
            background: linear-gradient(to bottom right, #fdf2f2, #ffe8d6);
            min-height: 100vh; /* Full height */
            display: flex;
            flex-direction: column;
        }

        h2 {
            text-align: center;
            padding: 20px;
            color: #333;
        }

        .cart-container {
            max-width: 900px;
            margin: auto;
            padding: 15px;
            flex: 1; /* Push footer to bottom */
        }

        .cart-item {
            background: white;
            border-radius: 12px;
            padding: 15px;
            margin-bottom: 15px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.06);
            display: flex;
            gap: 15px;
            align-items: center;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }

        .cart-item:hover {
            transform: translateY(-3px);
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }

        .item-img {
            width: 80px;
            height: 80px;
            border-radius: 8px;
            object-fit: cover;
            flex-shrink: 0;
        }

        .item-details {
            flex: 1;
        }

        .item-name {
            font-size: 18px;
            font-weight: 600;
            color: #222;
        }

        .item-price {
            font-size: 14px;
            color: #666;
            margin-top: 4px;
        }

        .quantity-controls {
            display: flex;
            align-items: center;
            gap: 5px;
            background: #f8f8f8;
            padding: 4px 8px;
            border-radius: 20px;
        }

        .quantity-btn {
            background: #ff4d4d;
            color: white;
            border: none;
            border-radius: 50%;
            width: 28px;
            height: 28px;
            cursor: pointer;
            font-size: 18px;
            display: flex;
            align-items: center;
            justify-content: center;
            transition: background 0.2s ease;
        }

        .quantity-btn:hover {
            background: #e63939;
        }

        .quantity-btn.inc {
            background: #28a745;
        }

        .quantity-btn.inc:hover {
            background: #218838;
        }

        .item-total {
            font-weight: bold;
            font-size: 16px;
            color: #333;
            margin-left: 15px;
        }

        /* Footer always at bottom */
        .cart-footer {
            background: white;
            padding: 15px;
            border-top: 1px solid #eee;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 -2px 8px rgba(0,0,0,0.05);
        }

        .grand-total {
            font-size: 18px;
            font-weight: bold;
            color: #333;
        }

        .continue-btn {
            background: #28a745;
            color: white;
            text-decoration: none;
            padding: 10px 15px;
            border-radius: 6px;
            font-size: 15px;
            transition: background 0.3s ease;
        }

        .continue-btn:hover {
            background: #218838;
        }

        /* Checkout Button */
        .checkout-btn {
            background: linear-gradient(135deg, #ff4d4d, #ff7f50);
            color: white;
            border: none;
            padding: 12px 25px;
            font-size: 16px;
            font-weight: bold;
            border-radius: 8px;
            cursor: pointer;
            box-shadow: 0 4px 12px rgba(255, 77, 77, 0.3);
            transition: all 0.3s ease;
        }

        .checkout-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 18px rgba(255, 77, 77, 0.4);
            background: linear-gradient(135deg, #ff3b3b, #ff7043);
        }
    </style>
</head>
<body>

<h2>Your Cart</h2>
<div class="cart-container">
<%
    double grandTotal = 0.0;

	Map<Integer, CartItem> mapItem = cart.getItems();
	
	Set<Entry<Integer, CartItem>> set = mapItem.entrySet();
	

    for (Entry<Integer, CartItem> entry : set) { // cart coming from the top session
        CartItem item = entry.getValue();
        double total = item.getPrice() * item.getQuantity(); //price come one time and item.getvalue it comes the set quantity from the cart.java
        grandTotal = grandTotal+total;
%>
    <div class="cart-item">
        <img src="<%= item.getImage() != null ? item.getImage() : "default-food.jpg" %>" alt="Item Image" class="item-img">

        <div class="item-details">
            <div class="item-name"><%= item.getName() %></div>
            <div class="item-price">₹<%= item.getPrice() %> each</div>
        </div>

        <div class="quantity-controls">
            <form action="cartServlet" method="post" style="margin:0;">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="menuId" value="<%= item.getMenuId() %>">
                <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
                <input type="hidden" name="restaurentId" value="<%= restaurentId %>">
                <button type="submit" class="quantity-btn" <%= item.getQuantity() <= 1 ? "disabled" : "" %>>-</button>
            </form>

            <span><%= item.getQuantity() %></span> <!-- it shows the number of items -->

            <form action="cartServlet" method="post" style="margin:0;">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="menuId" value="<%= item.getMenuId() %>">
                <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
                <input type="hidden" name="restaurentId" value="<%= restaurentId %>">
                <button type="submit" class="quantity-btn inc">+</button>
            </form>
        </div>

        <div class="item-total">₹<%= total %></div>

        <form action="cartServlet" method="post" style="margin-left:10px;">
            <input type="hidden" name="action" value="delete">
            <input type="hidden" name="menuId" value="<%= item.getMenuId() %>">
            <input type="hidden" name="restaurentId" value="<%= restaurentId %>">
            <button type="submit" class="quantity-btn" style="background:#6c757d;">&#128465;</button>
        </form>
    </div>
<%
    }
%>
</div>

<div class="cart-footer">
    <div class="grand-total">Total: ₹<%= grandTotal %></div>
    <div style="display: flex; gap: 10px;">
        <a href="menuServlet?id=<%= restaurentId %>" class="continue-btn">Continue Shopping</a>
                	
        	<% session.setAttribute("grandTotal", grandTotal);%>

        <form action="finalLogin" method="post" style="margin:0;">
        
            <button type="submit" class="checkout-btn">Checkout</button>
        </form>

    </div>
</div>

</body>
</html>
