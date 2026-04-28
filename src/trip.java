import java.time.LocalTime;
public class trip {
    private int tipId;
    private int cutomerId;
    private int driverId;
    private char pickup;
    private char drop;
    private char status;
    private int fare;
    private int startTime;
    private int endTime;

    trip(int id,char pickup,char drop,char status,int fare){
        this.tipId=id;
        this.pickup=pickup;
        this.drop=drop;
        this.fare=fare;
        this.status=status;
    }
}
