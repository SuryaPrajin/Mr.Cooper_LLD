public class driver {

    private int driverId;
    private char name;
    private int phone;
    private char vehicleDetails;
    private int rating;
    private char location;
    private boolean isOnline;
    private int earningToday;

    driver(int id,char name,int phone,char Details,int rating,char loc,boolean online,int earning){
        this.driverId=id;
        this.name=name;
        this.phone=phone;
        this.vehicleDetails=Details;
        this.rating=rating;
        this.location=loc;
        this.isOnline=online;
        this.earningToday=earning;
   }

    public int getDriverId() {
        return driverId;
    }

    public char getName() {
        return name;
    }

    public int getPhone() {
        return phone;
    }

    public char getVehicleDetails() {
        return vehicleDetails;
    }

    public int getRating() {
        return rating;
    }

    public char getLocation() {
        return location;
    }

    public int getEarningToday() {
        return earningToday;
    }
}
