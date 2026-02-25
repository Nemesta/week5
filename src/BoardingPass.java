
public class BoardingPass{
    private String seatNumber;
    private String gate;
    BoardingPass(String a, String b){
        this.seatNumber = a;
        this.gate = b;
    }

    @Override
    public String toString() {
        return (" Seat number: " + seatNumber + " Gate: " + gate);
    }
}

