<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
    
    <%@page import="java.sql.Connection"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.Statement"%>
<%@page import="com.connection.DBConnect"%>
<%@page import="com.model.AdminModel"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="description" content="">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta name="robots" content="all,follow">

  
    
    <!-- global stylesheets -->
    <link href="https://fonts.googleapis.com/css?family=Roboto+Condensed" rel="stylesheet">
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <link rel="stylesheet" href="font-awesome-4.7.0/css/font-awesome.min.css">
    <link rel="stylesheet" href="css/font-icon-style.css">
    <link rel="stylesheet" href="css/style.default.css" id="theme-stylesheet">

    <!-- Core stylesheets -->
    <link rel="stylesheet" href="css/ui-elements/card.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
	<%
	        Connection con = null;
	%>
    
  
<!--====================================================
                         MAIN NAVBAR
======================================================-->        
    <%@ include file="./component/topnavbar.jsp" %>

<!--====================================================
                        PAGE CONTENT
======================================================-->
    <div class="page-content d-flex align-items-stretch">

        <!--***** SIDE NAVBAR *****-->
        <%@ include file="./component/sidebar.jsp" %>

        <div class="content-inner">

            
            
            
                              
                               
                               <div class="row">
				                <div class="col-md-12">
				
				                    <!--***** USER INFO *****-->
				                    <div class="card form" style="padding: 20px">
				                        <div class="card-header">
				                            <h3><i class="fa fa-user-circle"></i> Add Booking</h3>
				                        </div>
				                        <br>
				                        <form method="post" action="/vehiclebookingsystem/AddBookingServelet">
									    <div class="row">
									    	<div class="col-md-6"> 
									            <div class="form-group">
									                <label for="vehicletype">Vehicle Type</label>
									                <select class="form-control" name="vehicletype" id="vehicletype">
									                    <%
								                       try {
								                           con = DBConnect.getConnection();
								                           String sql = "SELECT * FROM vehicle";
							
								                           PreparedStatement ps = con.prepareStatement(sql);
								                           ResultSet rs = ps.executeQuery();
							
								                           while (rs.next()) { 
								                        	   
								                        %>
			                                             <option value="<%= rs.getInt("vehicle_id") %>"><%= rs.getString("name") %></option>
			                                            
			                                            <%
							                                   }
							                                   con.close();
							                               } catch (Exception e) {
							                                   e.printStackTrace();
							                               }
							                           %>
									                </select>
									            </div>
									            <div class="form-group">
									                <label for="departure_time">Time</label>
									                <input type="time" class="form-control" name="booking_time" id="booking_time">
									            </div>
									            <div class="form-group">
									                <label for="departure_time">Date</label>
									                <input type="date" class="form-control" name="booking_date" id="booking_date">
									            </div>
									            
									            
									        </div>
									        <div class="col-md-6">
									        <div class="form-group">
									                <label for="start">Start point</label>
									                <select class="form-control" name="start" id="start">
									                    <%
								                       try {
								                           con = DBConnect.getConnection();
								                           String sql = "SELECT * FROM locations";
							
								                           PreparedStatement ps = con.prepareStatement(sql);
								                           ResultSet rs = ps.executeQuery();
							
								                           while (rs.next()) { 
								                        	   
								                        %>
			                                             <option value="<%= rs.getInt("location_id") %>"><%= rs.getString("location") %></option>
			                                            
			                                            <%
							                                   }
							                                   con.close();
							                               } catch (Exception e) {
							                                   e.printStackTrace();
							                               }
							                           %>
									                </select>
									            </div>
									            <div class="form-group">
									                <label for="end">End point</label>
									                <select class="form-control" name="end" id="end">
									                    <%
								                       try {
								                           con = DBConnect.getConnection();
								                           String sql = "SELECT * FROM locations";
							
								                           PreparedStatement ps = con.prepareStatement(sql);
								                           ResultSet rs = ps.executeQuery();
							
								                           while (rs.next()) { 
								                        	   
								                        %>
			                                             <option value="<%= rs.getInt("location_id") %>"><%= rs.getString("location") %></option>
			                                            
			                                            <%
							                                   }
							                                   con.close();
							                               } catch (Exception e) {
							                                   e.printStackTrace();
							                               }
							                           %>
									                </select>
									            </div>
									            <div class="form-group">
									                <label for="email">Email</label>
									                <input type="email" class="form-control" name="email" id="email">
									            </div>
									            <div class="form-group">
									                <label for="mobile">Mobile</label>
									                <input type="text" class="form-control" name="mobile" id="mobile">
									            </div>
									        </div>
									            
									        
									    </div> 
									    <button type="submit" class="btn btn-general btn-blue mr-2">Submit</button>  
									    <button type="reset" class="btn btn-general btn-white">Cancel</button> 
									</form>

				                    </div>
				                    </div>
                               </div>
                               </div>
                                    
    </div> 

    <!--Global Javascript -->
    <script src="js/jquery.min.js"></script>
    <script src="js/popper/popper.min.js"></script>
    <script src="js/tether.min.js"></script>
    <script src="js/bootstrap.min.js"></script>
    <script src="js/jquery.cookie.js"></script>
    <script src="js/jquery.validate.min.js"></script> 
    <script src="js/chart.min.js"></script> 
    <script src="js/front.js"></script> 
    
    <!--Core Javascript -->
    <script src="js/mychart.js"></script>

</body>
</html>