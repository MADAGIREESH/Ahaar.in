<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background-color: #f4f6f8;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
    }

    form {
        background: #ffffff;
        padding: 30px;
        border-radius: 14px;
        width: 360px;
        transition: all 0.3s ease;
        position: relative;
        box-sizing: border-box;
    }

    /* Gradient border animation */
    form::before {
        content: "";
        position: absolute;
        top: -2px; /* thin border */
        left: -2px;
        right: -2px;
        bottom: -2px;
        border-radius: 16px;
        background: linear-gradient(90deg, #ff00cc, #3333ff, #00ff99, #ffcc00, #ff0066);
        background-size: 400% 400%;
        animation: borderAnim 6s linear infinite;
        z-index: -1;
    }

    @keyframes borderAnim {
        0% { background-position: 0% 50%; }
        50% { background-position: 100% 50%; }
        100% { background-position: 0% 50%; }
    }

    label {
        font-size: 14px;
        font-weight: 600;
        color: #333;
        display: block;
        margin-bottom: 8px;
    }

    textarea, select, input[type="submit"] {
        width: 100%;
        padding: 12px;
        border-radius: 6px;
        border: 1px solid #ccc;
        font-size: 14px;
        margin-bottom: 20px;
        transition: all 0.3s ease;
        box-sizing: border-box;
    }

    textarea {
        resize: none;
        height: 80px;
    }

    textarea:focus, select:focus {
        border-color: #ff6600;
        outline: none;
        box-shadow: 0 0 0 2px rgba(255,102,0,0.2);
        background-color: #fffdf7;
    }

    select {
        background-color: #fff;
        cursor: pointer;
        color: #111;
        font-weight: 500;
    }

    select option {
        color: #111;
        background-color: #fefefe;
        font-weight: 500;
    }

    select:invalid {
        color: #888;
    }

    input[type="submit"] {
        background: linear-gradient(45deg, #ff6600, #ff0099);
        color: white;
        font-weight: bold;
        cursor: pointer;
        border: none;
        letter-spacing: 0.3px;
        box-shadow: 0 4px 8px rgba(255,102,0,0.25);
        transition: transform 0.2s ease, box-shadow 0.2s ease;
    }

    input[type="submit"]:hover {
        background: linear-gradient(45deg, #ff884d, #ff33aa);
        transform: translateY(-2px);
        box-shadow: 0 6px 14px rgba(255,102,0,0.3);
    }

    input[type="submit"]:active {
        transform: scale(0.98);
    }
</style>
</head>
<body>
<form action="checkoutServlet" method="post">
    <label for="address">Delivery Address:</label>
    <textarea name="address" placeholder="Enter your delivery address"></textarea>

    <label for="paymentMethod">Payment Method:</label>
    <select name="paymentMethod" required> 
        <option value="" disabled selected hidden>Select payment mode</option>
        <option value="OnlinePayment">Online Payment</option> 
        <option value="DebitCard">Debit Card</option> 
        <option value="CreditCard">Credit Card</option> 
        <option value="cash">Cash on delivery</option> 
    </select>

    <input type="submit" value="Place Order">
</form>
</body>
</html>
