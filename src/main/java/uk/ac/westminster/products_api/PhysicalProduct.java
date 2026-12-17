
package uk.ac.westminster.products_api;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PhysicalProduct extends Product implements Discountable {

    private double weightKg;
    private String dimensions;
    private double discountedPrice;

    public PhysicalProduct() {}

    // Used for JSON too, so a posted product starts at its full price.
    @JsonCreator
    public PhysicalProduct(@JsonProperty("id") Long id,
                           @JsonProperty("name") String name,
                           @JsonProperty("price") double price,
                           @JsonProperty("weightKg") double weightKg,
                           @JsonProperty("dimensions") String dimensions) {
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
        this.discountedPrice = price;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }

    @Override
    public String getSummary() {
        return "Physical: " + getName()
                + " | Weight: " + weightKg + "kg"
                + " | Dimensions: " + dimensions;
    }

    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);

        this.discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}
