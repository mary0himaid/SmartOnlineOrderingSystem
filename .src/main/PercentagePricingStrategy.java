public class PercentagePricingStrategy implements PricingStrategy {

    private double percentage;

    public PercentagePricingStrategy(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice - (basePrice * percentage / 100);
    }
}

