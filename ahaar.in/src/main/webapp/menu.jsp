<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ahaar.in.DAOimpl.MenuImpl, java.util.*, ahaar.in.Models.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>AHAAR</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f8f9fa;
            margin: 0;
            padding: 20px;
        }

        .menu-card {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background-color: #fff;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
            margin-bottom: 20px;
            overflow: hidden;
            padding: 15px;
            transition: transform 0.2s;
        }

        .menu-card:hover {
            transform: scale(1.01);
        }

        .menu-img {
            width: 200px;
            height: 150px;
            object-fit: cover;
            border-radius: 10px;
            margin-right: 20px;
        }

        .menu-content {
            display: flex;
            align-items: center;
            flex: 1;
        }

        .menu-details {
            display: flex;
            flex-direction: column;
            justify-content: space-between;
        }

        .menu-name {
            font-size: 20px;
            font-weight: bold;
            margin-bottom: 8px;
        }

        .menu-rating {
            color: #ff9800;
            font-weight: 600;
            margin-bottom: 5px;
        }

        .menu-price {
            color: #333;
            font-size: 18px;
            font-weight: bold;
        }

        .menu-actions {
            margin-left: 20px;
        }

        .add-cart-btn {
            background-color: #28a745;
            color: white;
            border: none;
            padding: 10px 20px;
            font-size: 16px;
            border-radius: 8px;
            cursor: pointer;
            transition: background-color 0.3s;
        }

        .add-cart-btn:hover {
            background-color: #218838;
        }

    </style>
</head>
<body>

<%
    String restaurentName=(String)request.getAttribute("restaurentName");

	List<MenuPojo> list=(List<MenuPojo>)request.getAttribute("menuList");
	
    for(MenuPojo x : list) {
%>
    <div class="menu-card">
        <div class="menu-content">
            <img src="<%= x.getImagePath() %>" class="menu-img" alt="Food Image">
            <div class="menu-details">
            
                <%-- <div class="menu-name"><%= restaurentName %></div>--%>
                
                
                <div class="menu-name"><%= x.getItemName() %></div>
                <div class="menu-rating">⭐ <%= x.getRating() %>/5</div>
                <div class="menu-price">₹<%= x.getPrice() %></div>
            </div>
        </div>
        <div class="menu-actions" method="post">
        
        <%-- <a href="cartItem?menuId=<%= x.getMenuId() %>" class="add-cart-btn">Add to Cart</a> --%>
        
            <form action="cartServlet" method="post">
                <input type="hidden" name="menuId" value="<%= x.getMenuId() %>">
                <input type="hidden" name="quantity" value="1" min="1">
                <input type="hidden" name= "restaurentId" value="<%= x.getRestaurentId() %>">
                <input type="hidden" name= "action" value="add">
                <input type="submit" class="add-cart-btn" value="Add to Cart">
            </form>
            
        </div>
    </div>
<%
    }
%>

</body>
</html>
