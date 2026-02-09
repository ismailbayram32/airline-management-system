package IsmailEmir;

public class SeatManager {
    public void createSeatingArrangement(Plane p) {
        Seat[][] matrix = p.getSeatMatrix();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
            	SeatClass type = null;
                if(i < 5) {
                	type = SeatClass.BUSINESS;
                }
                else {
                	type = SeatClass.ECONOMY;
                }
                matrix[i][j] = new Seat((i + 1) + "" + (char) ('A' + j), type, 150.0, false);
            }
        }
    }
    
    public int getAvailableSeats(Flight f) {
    	Seat[][] matrix = f.getPlane().getSeatMatrix();
    	int num = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
            	if(matrix[i][j].isReserveStatus() == false) {
            		num += 1;
            	}
            }
        }
        return num;
    }
    
    public boolean bookSeat(Flight f, String seatNum) {
    	Seat[][] matrix = f.getPlane().getSeatMatrix();
        for (Seat[] row : matrix) {
            for (Seat s : row) {
                if (s.getSeatNum().equals(seatNum)) {
                    return s.reserve(); 
                }
            }
        }
        return false;
    }
}