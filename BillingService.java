public class BillingService implements Service {

    @Override
    public double calculateBill(int days, double rate) {
        return days * rate;
    }

    public void generateBill(int roomNumber, String roomType, int days, double pricePerDay) {
        double roomCharge = calculateBill(days, pricePerDay);
        double tax = 0.12 * roomCharge;
        double serviceCharge = 500;
        double finalBill = roomCharge + tax + serviceCharge;

        System.out.println("=================================");
        System.out.println("           BILL DETAILS");
        System.out.println("=================================");
        System.out.println("Room Number    : " + roomNumber);
        System.out.println("Room Type      : " + roomType);
        System.out.println("Days Stayed    : " + days);
        System.out.println("Room Charge    : Rs. " + roomCharge);
        System.out.println("Tax (12%)      : Rs. " + tax);
        System.out.println("Service Charge : Rs. " + serviceCharge);
        System.out.println("----------------------------------");
        System.out.println("Final Amount   : Rs. " + finalBill);
        System.out.println("=================================");
    }
}
