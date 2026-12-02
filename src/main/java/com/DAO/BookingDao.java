package com.DAO;

import java.sql.Connection;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.connection.DBConnect;

public class BookingDao {

	public BookingDao() {
		// TODO Auto-generated constructor stub
	}
	
	private static Connection con = null;
	private static Statement stmt = null;
	
	public static boolean addBooking(int vehicleType, String email, String mobile, String bookingtime, String booking_date, int start, int end) {
		
		boolean isSuccess = false;
		
		Date todaysDate = new Date();
        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        
        String DateAndTime = df2.format(todaysDate);
		
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			
			String sql = "INSERT INTO booking VALUES (0, '"+email+"', '"+mobile+"', '"+booking_date+"', '"+bookingtime+"', "+start+", "+end+", "+vehicleType+", '"+DateAndTime+"')";
			
			int rs = stmt.executeUpdate(sql);
			
			if (rs > 0) {
				
				isSuccess = true;
				
			}else {
				isSuccess = false;
			}
			 
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		return isSuccess;
		
	}
	
	public static boolean updateBooking(int id, int vehicleType, String email, String mobile, String bookingtime, String booking_date, int start, int end) {
		
        boolean isSuccess = false;
		
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			
			
			
			String sql = "UPDATE booking SET vehicle_vehicle_id='"+vehicleType+"', email='"+email+"', mobile='"+mobile+"', date='"+booking_date+"', time='"+bookingtime+"', start_point='"+start+"', end_point='"+end+"' WHERE booking_id = '"+id+"'";
			
			int rs = stmt.executeUpdate(sql);
			
			if (rs > 0) {
				
				isSuccess = true;
				
			}else {
				isSuccess = false;
			}
			 
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		return isSuccess;
		
	}

}
