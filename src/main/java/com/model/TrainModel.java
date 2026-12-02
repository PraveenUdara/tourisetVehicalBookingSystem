package com.model;

public class TrainModel {
	
	private int scheduleId;
    private int trainId;
    private int departureStationId;
    private int arrivalStationId;
    private String departureTime;
    private String arrivalTime;
    private String distence;
    private String frequency;
    private String createdAt;
    private String updatedAt;

	
	public TrainModel(int scheduleId, int trainId, int departureStationId, int arrivalStationId, String departureTime,
			String arrivalTime, String distence, String frequency, String createdAt, String updatedAt) {
		super();
		this.scheduleId = scheduleId;
		this.trainId = trainId;
		this.departureStationId = departureStationId;
		this.arrivalStationId = arrivalStationId;
		this.departureTime = departureTime;
		this.arrivalTime = arrivalTime;
		this.distence = distence;
		this.frequency = frequency;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public TrainModel() {
		
	}

	public int getScheduleId() {
		return scheduleId;
	}

	public int getTrainId() {
		return trainId;
	}

	public int getDepartureStationId() {
		return departureStationId;
	}

	public int getArrivalStationId() {
		return arrivalStationId;
	}

	public String getDepartureTime() {
		return departureTime;
	}

	public String getArrivalTime() {
		return arrivalTime;
	}

	public String getDistence() {
		return distence;
	}

	public String getFrequency() {
		return frequency;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public String getUpdatedAt() {
		return updatedAt;
	}

	public void setScheduleId(int scheduleId) {
		this.scheduleId = scheduleId;
	}

	public void setTrainId(int trainId) {
		this.trainId = trainId;
	}

	public void setDepartureStationId(int departureStationId) {
		this.departureStationId = departureStationId;
	}

	public void setArrivalStationId(int arrivalStationId) {
		this.arrivalStationId = arrivalStationId;
	}

	public void setDepartureTime(String departureTime) {
		this.departureTime = departureTime;
	}

	public void setArrivalTime(String arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public void setDistence(String distence) {
		this.distence = distence;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedAt(String updatedAt) {
		this.updatedAt = updatedAt;
	}

	
}
