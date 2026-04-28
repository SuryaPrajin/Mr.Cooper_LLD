import java.awt.*;

public class customer {
    private int customerId;
    private char name;
    private int phone;
    private List savedPayment;
    private int rating;
    private List tripHistory;

    customer(int id, char name, int phone, List savedPayment, int rating,List tripHistory){
        this.customerId=id;
        this.name=name;
        this.phone=phone;
        this.savedPayment=savedPayment;
        this.rating=rating;
        this.tripHistory=tripHistory;
    }

    public int getCustomerId() {
        return customerId;
    }

    public char getName() {
        return name;
    }

    public int getPhone() {
        return phone;
    }

    public int getRating() {
        return rating;
    }

    public List getSavedPayment() {
        return savedPayment;
    }

    public List getTripHistory() {
        return tripHistory;
    }
    public void requestRide(char customerId)
}

