package com.model;

public class BookingModel {
	
	private int bookingId;
    private String email;
    private String mobile;
    private String bookingDate;
    private String time;
    private int startpoint;
    private int endpoint;
    private String createDate;
    private int vehicletype;

	public BookingModel() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param bookingId
	 * @param email
	 * @param mobile
	 * @param bookingDate
	 * @param time
	 * @param startpoint
	 * @param endpoint
	 * @param createDate
	 * @param vehicletype
	 */
	public BookingModel(int bookingId, String email, String mobile, String bookingDate, String time, int startpoint,
			int endpoint, String createDate, int vehicletype) {
		super();
		this.bookingId = bookingId;
		this.email = email;
		this.mobile = mobile;
		this.bookingDate = bookingDate;
		this.time = time;
		this.startpoint = startpoint;
		this.endpoint = endpoint;
		this.createDate = createDate;
		this.vehicletype = vehicletype;
	}

	public int getBookingId() {
		return bookingId;
	}

	public String getEmail() {
		return email;
	}

	public String getMobile() {
		return mobile;
	}

	public String getBookingDate() {
		return bookingDate;
	}

	public String getTime() {
		return time;
	}

	public int getStartpoint() {
		return startpoint;
	}

	public int getEndpoint() {
		return endpoint;
	}

	public String getCreateDate() {
		return createDate;
	}

	public int getVehicletype() {
		return vehicletype;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public void setBookingDate(String bookingDate) {
		this.bookingDate = bookingDate;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public void setStartpoint(int startpoint) {
		this.startpoint = startpoint;
	}

	public void setEndpoint(int endpoint) {
		this.endpoint = endpoint;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}

	public void setVehicletype(int vehicletype) {
		this.vehicletype = vehicletype;
	}

	

	
	
}
