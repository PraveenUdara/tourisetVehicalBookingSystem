package com.DAO;

import java.sql.Connection;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.connection.DBConnect;

public class TrainDao {

	public TrainDao() {
		// TODO Auto-generated constructor stub
	}
	
	private static Connection con = null;
	private static Statement stmt = null;
	
	public static boolean addTrain(int tainId, int arrivalId, int departureId, String distance, String arrivalTime, String departureTime, String frequency) {
		
		boolean isSuccess = false;
		
		Date todaysDate = new Date();
        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        
        String DateAndTime = df2.format(todaysDate);
		
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			
			String sql = "INSERT INTO train_schedule VALUES (0, "+tainId+", '"+distance+"', "+departureId+", "+arrivalId+", '"+departureTime+"', '"+arrivalTime+"', '"+frequency+"', '"+DateAndTime+"', '"+DateAndTime+"')";
			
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
	
	public static boolean updateTrain(int scheduleId, int tainId, int arrivalId, int departureId, String distance, String arrivalTime, String departureTime, String frequency) {
		
        boolean isSuccess = false;
		
		try {
			con = DBConnect.getConnection();
			stmt = con.createStatement();
			
			Date todaysDate = new Date();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        
	        String DateAndTime = df2.format(todaysDate);
			
			String sql = "UPDATE train_schedule SET trains_train_id='"+tainId+"', distance='"+distance+"', departure_station_id='"+departureId+"', arrival_station_id='"+arrivalId+"', departure_time='"+departureTime+"', arrival_time='"+arrivalTime+"', frequency='"+frequency+"', updated_at='"+DateAndTime+"' WHERE schedule_id = '"+scheduleId+"'";
			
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
