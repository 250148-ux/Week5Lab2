package AviationManagement;

public class Flight {
    private int flightID;
    private String destination;
    private BoardingPass boardingPass;

    public Flight(int flightID, String destination, String seatNumber, String gate) {
        this.flightID = flightID;
        this.destination = destination;
        this.boardingPass=new BoardingPass(seatNumber, gate);
    }

    @Override
    public String toString() {
        return "Flight ID: " + flightID +
                ", Destination: " + destination +
                ", Boarding Pass: [" + boardingPass + "]";
    }

}
