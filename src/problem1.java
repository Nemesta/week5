public class problem1 {
    public static void main(String[] args) {
        Flight flight = new Flight(
                "ID01",
                "Nukus",
                "12A",
                "7"
        );
        System.out.println(flight.take() );
        flight = null;
    }
}