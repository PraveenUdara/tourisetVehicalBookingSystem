package com.servelet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.BookingDao;

/**
 * Servlet implementation class UpdateBookingServelet
 */
@WebServlet("/UpdateBookingServelet")
public class UpdateBookingServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateBookingServelet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int vehicletype = Integer.parseInt(request.getParameter("vehicletype"));
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String bookingtime = request.getParameter("booking_time");
        String bookingDate = request.getParameter("booking_date");
        int start = Integer.parseInt(request.getParameter("start"));
        int end = Integer.parseInt(request.getParameter("end"));
        int id = Integer.parseInt(request.getParameter("id"));
        
        boolean isTrue;
		isTrue = BookingDao.updateBooking(id, vehicletype, email, mobile, bookingtime, bookingDate, start, end);
		
		if (isTrue == true) {
			response.sendRedirect("./mainAdminDashboard.jsp");
		} else {
			response.sendRedirect("./mainAdminDashboard.jsp");
		}
	}

}
