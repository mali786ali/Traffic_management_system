public class Vehicle {

    private int vehicleId;
    private String vehicleNumber;
    private String ownerName;
    private String vehicleType;
    private String currentLocation;
    private String destination;
    private boolean isEmergency;
    private int priorityLevel;
    private String entryTime;
    private String status;

   
    public Vehicle() {
    }

    public Vehicle(int vehicleId,
                   String vehicleNumber,
                   String ownerName,
                   String vehicleType,
                   String currentLocation,
                   String destination,
                   boolean isEmergency,
                   int priorityLevel,
                   String entryTime,
                   String status) {

        this.vehicleId = vehicleId;
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.currentLocation = currentLocation;
        this.destination = destination;
        this.isEmergency = isEmergency;
        this.priorityLevel = priorityLevel;
        this.entryTime = entryTime;
        this.status = status;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public String getDestination() {
        return destination;
    }

    public boolean isEmergency() {
        return isEmergency;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public String getEntryTime() {
        return entryTime;
    }

    public String getStatus() {
        return status;
    }
    
    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setEmergency(boolean emergency) {
        isEmergency = emergency;
    }

    public void setPriorityLevel(int priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void registerVehicle() {
        System.out.println("Vehicle Registered Successfully.");
    }

    public void updateLocation(String newLocation) {
        this.currentLocation = newLocation;
        System.out.println("Location Updated to: " + newLocation);
    }

    public void markEmergency(int priorityLevel) {
        this.isEmergency = true;
        this.priorityLevel = priorityLevel;

        System.out.println("Emergency Vehicle Activated.");
    }

    public void exitCity() {
        this.status = "Exited";
        System.out.println(vehicleNumber + " has exited the city.");
    }

    public void displayVehicleInfo() {

        System.out.println("\n===== Vehicle Information =====");

        System.out.println("ID: " + vehicleId);
        System.out.println("Number: " + vehicleNumber);
        System.out.println("Owner: " + ownerName);
        System.out.println("Type: " + vehicleType);
        System.out.println("Current Location: " + currentLocation);
        System.out.println("Destination: " + destination);
        System.out.println("Emergency: " + isEmergency);
        System.out.println("Priority: " + priorityLevel);
        System.out.println("Entry Time: " + entryTime);
        System.out.println("Status: " + status);

        System.out.println("===============================");
    }
}
