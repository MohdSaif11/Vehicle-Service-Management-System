package VehicleService;

public class ServiceDTO {
	private int serviceId;
	private String customerName;
	private String vehicleNumber;
	private String serviceType;
	private double cost;


	public ServiceDTO() {}


	public ServiceDTO(int serviceId, String customerName,
	String vehicleNumber, String serviceType, double cost) {
	this.serviceId = serviceId;
	this.customerName = customerName;
	this.vehicleNumber = vehicleNumber;
	this.serviceType = serviceType;
	this.cost = cost;
	}


	public int getServiceId() {
	return serviceId;
	}


	public void setServiceId(int serviceId) {
	this.serviceId = serviceId;
	}


	public String getCustomerName() {
	return customerName;
	}


	public void setCustomerName(String customerName) {
	this.customerName = customerName;
	}


	public String getVehicleNumber() {
	return vehicleNumber;
	}


	public void setVehicleNumber(String vehicleNumber) {
	this.vehicleNumber = vehicleNumber;
	}


	public String getServiceType() {
	return serviceType;
	}


	public void setServiceType(String serviceType) {
	this.serviceType = serviceType;
	}


	public double getCost() {
	return cost;
	}


	public void setCost(double cost) {
	this.cost = cost;
	}
}

