package ahaar.in.Models;

import java.sql.Timestamp;

public class OrdersPojo {
	
	private int OrderId;
	private int UserId;
	private int RestaurentId;
	private Timestamp OrderDate;
	private double TotalAmount;
	private String Status;
	private String PaymentMode;
	private String Address;
	
	
	
	
	public OrdersPojo() {
	}



	public OrdersPojo(int userId, int restaurentId, Timestamp orderDate, double totalAmount, String status,
			String paymentMode, String address) {
		UserId = userId;
		RestaurentId = restaurentId;
		OrderDate = orderDate;
		TotalAmount = totalAmount;
		Status = status;
		PaymentMode = paymentMode;
		Address = address;
	}


	public OrdersPojo(int orderId, int userId, int restaurentId, Timestamp orderDate, double totalAmount, String status,
			String paymentMode, String address) {
		OrderId = orderId;
		UserId = userId;
		RestaurentId = restaurentId;
		OrderDate = orderDate;
		TotalAmount = totalAmount;
		Status = status;
		PaymentMode = paymentMode;
		Address = address;
	}



	public int getOrderId() {
		return OrderId;
	}



	public void setOrderId(int orderId) {
		OrderId = orderId;
	}



	public int getUserId() {
		return UserId;
	}



	public void setUserId(int userId) {
		UserId = userId;
	}



	public int getRestaurentId() {
		return RestaurentId;
	}



	public void setRestaurentId(int restaurentId) {
		RestaurentId = restaurentId;
	}



	public Timestamp getOrderDate() {
		return OrderDate;
	}



	public void setOrderDate(Timestamp orderDate) {
		OrderDate = orderDate;
	}



	public double getTotalAmount() {
		return TotalAmount;
	}



	public void setTotalAmount(double totalAmount) {
		TotalAmount = totalAmount;
	}



	public String getStatus() {
		return Status;
	}



	public void setStatus(String status) {
		Status = status;
	}



	public String getPaymentMode() {
		return PaymentMode;
	}



	public void setPaymentMode(String paymentMode) {
		PaymentMode = paymentMode;
	}



	public String getAddress() {
		return Address;
	}



	public void setAddress(String address) {
		Address = address;
	}



	@Override
	public String toString() {
		return "OrdersPojo [OrderId=" + OrderId + ", UserId=" + UserId + ", RestaurentId=" + RestaurentId
				+ ", OrderDate=" + OrderDate + ", TotalAmount=" + TotalAmount + ", Status=" + Status + ", PaymentMode="
				+ PaymentMode + ", Address=" + Address + "]";
	}
	



}
