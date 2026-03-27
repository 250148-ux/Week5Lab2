package AviationManagement;

public class BoardingPass {
    private String seatNumber, gate;

    public BoardingPass(String seatNumber, String gate) {
        this.seatNumber = seatNumber;
        this.gate = gate;
    }

    @Override
    public String toString() {
        return "Seat: " + seatNumber + ", Gate: " + gate;
    }
}
