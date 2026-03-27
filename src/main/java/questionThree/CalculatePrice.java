package questionThree;

public class CalculatePrice {
    private static final double DISCOUNT_FOR_TYPE_ONE = 0.1;
    private static final double DISCOUNT_FOR_TYPE_TWO = 0.15;
    private static final double DISCOUNT_FOR_HOLIDAY = 0.05;

    public double classifyDiscount(CustomerType customerType, boolean holiday) {
        double discount = 0;

        if (customerType == CustomerType.TYPE_ONE) discount = DISCOUNT_FOR_TYPE_ONE;
        else if (customerType == CustomerType.TYPE_TWO) discount = DISCOUNT_FOR_TYPE_TWO;

        if (holiday) discount += DISCOUNT_FOR_HOLIDAY;

        return discount;
    }

    public double calculatePrice(double basePrice, double discount) {
        return basePrice * (1 - discount);
    }
}
