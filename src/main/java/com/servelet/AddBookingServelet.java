package com.servelet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.BookingDao;


@WebServlet("/AddBookingServelet")
public class AddBookingServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public AddBookingServelet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
        int vehicletype = Integer.parseInt(request.getParameter("vehicletype"));
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String bookingtime = request.getParameter("booking_time");
        String bookingDate = request.getParameter("booking_date");
        int start = Integer.parseInt(request.getParameter("start"));
        int end = Integer.parseInt(request.getParameter("end"));
        
        boolean isTrue;
		isTrue = BookingDao.addBooking(vehicletype, email, mobile, bookingtime, bookingDate, start, end);
		
		if (isTrue == true) {
			response.sendRedirect("./addBooking.jsp");
		} else {
			response.sendRedirect("./addBooking.jsp");
		}
	}

}
