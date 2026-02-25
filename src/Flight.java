public class Flight {
    private String flightID;
    private String destination;
    private BoardingPass boardingPass;  // Composition
    public Flight(String flightID, String destination,
                  String seatNumber, String gate) {
        this.flightID = flightID;
        this.destination = destination;
        this.boardingPass = new BoardingPass(seatNumber, gate);
    }
    public String take() {
        return  ("Flight ID: " + flightID + " destination: " + destination + boardingPass.toString());
    }
}