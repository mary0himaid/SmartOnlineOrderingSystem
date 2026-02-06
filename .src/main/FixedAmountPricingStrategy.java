public class FixedAmountPricingStrategy implements PricingStrategy {

    private double discountAmount;

    public FixedAmountPricingStrategy(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice - discountAmount;
    }
}
