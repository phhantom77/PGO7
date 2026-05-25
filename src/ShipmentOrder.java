public abstract class ShipmentOrder implements SummaryPrintable {
    private String orderNumber;
    private String customerName;
    private double distanceKm;
    private double baseFee;
    private boolean insured;
    private double lastCalculatedPrice;

    public ShipmentOrder(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }

    public String getOrderNumber() { return orderNumber; }
    public String getCustomerName() { return customerName; }
    public double getDistanceKm() { return distanceKm; }
    public double getBaseFee() { return baseFee; }
    public boolean isInsured() { return insured; }
    public double getLastCalculatedPrice() { return lastCalculatedPrice; }

    // The Template Method (Final so subclasses cannot change the algorithm order)
    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        lastCalculatedPrice = price;
        printProcessingResult();
    }

    private void validateOrder() {
        if (orderNumber == null || orderNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Order number cannot be empty.");
        }
        if (distanceKm <= 0) {
            throw new IllegalArgumentException("Distance must be greater than zero.");
        }
    }

    protected void validateSpecificRules() {
        // Hook method: empty default implementation
    }

    private double applyInsurance(double price) {
        if (insured) {
            return price * 1.07; // Adds 7%
        }
        return price;
    }

    protected double applyBusinessDiscount(double price) {
        // Hook method: returns the same price by default
        return price;
    }

    private void printProcessingResult() {
        System.out.println("Processed order: " + orderNumber + " | Final price: " + String.format("%.2f PLN", lastCalculatedPrice));
    }

    @Override
    public String buildSummaryLine() {
        return String.format("[%s] %s - %s: %.2f PLN", orderNumber, customerName, getShipmentType(), lastCalculatedPrice);
    }

    protected abstract double calculateBasePrice();
    protected abstract double calculateAdditionalFee();
    public abstract String getShipmentType();
}
