

public abstract class Vehicle {

    protected int vehicleId;
    protected String vehicleName;
    protected double rentPerDay;
    protected String availability;

    public Vehicle(int vehicleId, String vehicleName,
                   double rentPerDay, String availability) {

        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.rentPerDay = rentPerDay;
        this.availability = availability;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public abstract double calculateRent(int days);

    public abstract String getVehicleType();
}