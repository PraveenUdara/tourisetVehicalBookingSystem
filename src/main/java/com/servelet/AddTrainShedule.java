package com.servelet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.TrainDao;


@WebServlet("/AddTrainShedule")
public class AddTrainShedule extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public AddTrainShedule() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int trainId = Integer.parseInt(request.getParameter("train_name"));
        int departureStationId = Integer.parseInt(request.getParameter("departure_station"));
        String distance = request.getParameter("distance");
        int arrivalStationId = Integer.parseInt(request.getParameter("arrival_station"));
        String arrivalTime = request.getParameter("arrival_time");
        String departureTime = request.getParameter("departure_time");
        String frequency = request.getParameter("frequency");
        
        boolean isTrue;
		isTrue = TrainDao.addTrain(trainId, arrivalStationId, departureStationId, distance, arrivalTime, departureTime, frequency);
		
		if (isTrue == true) {
			response.sendRedirect("./addShedule.jsp");
		} else {
			response.sendRedirect("./addShedule.jsp");
		}
	}

}
