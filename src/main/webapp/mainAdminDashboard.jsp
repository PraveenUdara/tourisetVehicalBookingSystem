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

            <!--***** REPORT-1 *****-->     
            <div class="row" id="report1">
            	
            </div>
            
            
                              
                               
                               <div class="row">
				                <div class="col-md-12">
				
				                    <!--***** USER INFO *****-->
				                    <div class="row mb-2">
							            <div class="col-lg-12">
							              <div class="card">
							                <div class="card-body">
							                  <h5 class="card-title mb-4">Bookings</h5>
							                  <div class="table-responsive">
							                    <table class="table center-aligned-table">
							                      <thead>
							                        <tr class="text-primary">
							                          <th>Email</th>
							                          <th>Mobile</th>
							                          <th>Date</th>
							                          <th>Time</th>
							                          <th>Start Point</th>
							                          <th>End Point</th>
							                          <th>vehicle Type</th>
							                          <th></th>
							                          <th></th>
							                        </tr>
							                      </thead>
							                      <%
							                       try {
							                           con = DBConnect.getConnection();
							                           String sql = "SELECT b.*, v.name, l1.location AS startpoint, l2.location AS endpoint " +
							                                   "FROM booking b " +
							                                   "INNER JOIN vehicle v ON b.vehicle_vehicle_id = v.vehicle_id " +
							                                   "INNER JOIN locations l1 ON b.start_point = l1.location_id " +
							                                   "INNER JOIN locations l2 ON b.end_point = l2.location_id";
						
							                           PreparedStatement ps = con.prepareStatement(sql);
							                           ResultSet rs = ps.executeQuery();
						
							                           while (rs.next()) { 
							                        	   String mob = rs.getString(1);
							                        %>
							                      <tbody>
							                        <tr class="">
							                          <td><%=rs.getString("email")%></td>
							                          <td><%=rs.getString("mobile")%></td>
							                          <td><%=rs.getString("date")%></td>
							                          <td><%=rs.getString("time")%></td>
							                          <td><%=rs.getString("startpoint")%></td>
							                          <td><%=rs.getString("endpoint")%></td>
							                          <td><%=rs.getString("name")%></td>
							                          <td><a href="manageBooking.jsp?id=<%=mob%>" class="btn btn-primary btn-sm">Manage</a></td>
							                          <td><a href="deleteBooking.jsp?id=<%=mob%>" class="btn btn-danger btn-sm">Remove</a></td>
							                        </tr>							                        
							                      </tbody>
							                      <%
						                                   }
						                                   con.close();
						                               } catch (Exception e) {
						                                   e.printStackTrace();
						                               }
						                           %>
							                    </table>
							                  </div>
							                </div>
							              </div>
							            </div>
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