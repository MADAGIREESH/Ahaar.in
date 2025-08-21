package ahaar.in.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import ahaar.in.DAO.OrdersDAO;
import ahaar.in.Models.OrdersPojo;
import ahaar.in.jdbcConnections.Connections;

public class OrdersImpl implements OrdersDAO{

	private static final String INSERT_QUERY = "INSERT INTO `orders`(`UserId`,`RestaurentId`,`OrderDate`,`TotalAmount`,`Status`,`PaymentMode`,`Address`) VALUES (?, ?, ?, ?, ?, ?, ?)";
	private static final String UPDATE_QUERY = "UPDATE `orders` SET `PaymentMode`=? WHERE `OrderId`=?";
	private static final String DELETE_QUERY = "DELETE FROM `orders` WHERE `OrderId`=?";
	private static final String SELECTALL_QUERY = "SELECT * FROM `orders`";
	private static final String SELECT_QUERY = "SELECT * FROM `orders` WHERE `OrderId`=?";


	@Override
	public int addorder(OrdersPojo order) {

		Connection con = Connections.getConnection();
		int orderId=0;
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(INSERT_QUERY,Statement.RETURN_GENERATED_KEYS);
//			pmt.setInt(1,order.getOrderId());
			pmt.setInt(1,order.getUserId());
			pmt.setInt(2,order.getRestaurentId());
			pmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
			pmt.setDouble(4, order.getTotalAmount());
			pmt.setString(5, order.getStatus());
			pmt.setString(6, order.getPaymentMode());
			pmt.setString(7, order.getAddress());


			a = pmt.executeUpdate();
			System.out.print(a);
			if(a==0) {
				System.out.println("details are not inserted in the orders table");
			}
			
			ResultSet ids = pmt.getGeneratedKeys();
			
			
			while(ids.next()) { // this is used for the returning the generated key auto increament
				orderId=ids.getInt(1); 
			}
			System.out.println(orderId);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return orderId;
	}




	@Override
	public int Updateorder(OrdersPojo order) {

		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(UPDATE_QUERY);
			pmt.setString(1,order.getPaymentMode());
			pmt.setInt(2,order.getOrderId());

			a = pmt.executeUpdate();	


		} catch (SQLException e) {
			e.printStackTrace();
		}

		return a;
	}




	@Override
	public int deleteorder(int id) {
		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(DELETE_QUERY);

			pmt.setInt(1,id);
			a = pmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return a;
	}


	

	@Override
	public List<OrdersPojo> getAllorders() {
		List<OrdersPojo> list = new ArrayList<>();

		OrdersPojo order;

		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECTALL_QUERY);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {

				int OrderId = res.getInt("OrderId");
				int UserId = res.getInt("UserId");
				int RestaurentId = res.getInt("RestaurentId");
				Timestamp OrderDate = res.getTimestamp("OrderDate");
				double TotalAmount = res.getDouble("TotalAmount");
				String Status = res.getString("Status");
				String PaymentMode = res.getString("PaymentMode");
				String Address = res.getString("Address");

				order= new OrdersPojo(OrderId,UserId,RestaurentId,OrderDate,TotalAmount,Status,PaymentMode,Address);

				list.add(order);

			}


		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}






	@Override
	public OrdersPojo getorder(int id) {

		OrdersPojo order=null;
		
		
		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECT_QUERY);
			
			pmt.setInt(1, id);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {

				int OrderId = res.getInt("OrderId");
				int UserId = res.getInt("UserId");
				int RestaurentId = res.getInt("RestaurentId");
				Timestamp OrderDate = res.getTimestamp("OrderDate");
				double TotalAmount = res.getDouble("TotalAmount");
				String Status = res.getString("Status");
				String PaymentMode = res.getString("PaymentMode");
				String Address = res.getString("Address");

				order= new OrdersPojo(OrderId,UserId,RestaurentId,OrderDate,TotalAmount,Status,PaymentMode,Address);


			}


		} catch (SQLException e) {
			e.printStackTrace();
		}

		return order;
	}

}
