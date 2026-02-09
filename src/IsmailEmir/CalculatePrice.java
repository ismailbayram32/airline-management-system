package IsmailEmir;

public class CalculatePrice {
	public static double calculate(Seat s, Baggage b) {
        double totalPrice = s.getPrice();
        double weightLimit;
        double extraFeePerKg;
 
        if (s.getType() == SeatClass.BUSINESS) {
            totalPrice = totalPrice * 2;
            weightLimit = 30.0;    
            extraFeePerKg = 15.0;
        } 
        else {
            weightLimit = 20.0;
            extraFeePerKg = 25.0;
        }
 
        if (b.getWeight() > weightLimit) {
            double extraWeight = b.getWeight() - weightLimit;
            totalPrice += (extraWeight * extraFeePerKg);
        }
 
        return totalPrice;
    }
}
