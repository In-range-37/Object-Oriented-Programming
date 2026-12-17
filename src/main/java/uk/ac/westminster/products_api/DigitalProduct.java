package uk.ac.westminster.products_api;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class DigitalProduct extends Product implements Discountable{

    private double discountedPrice;
    @Override
    public void applyDiscount( double rate) {
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException("Discount must be between 0 and 20%");
        }
        this.discountedPrice =  getPrice() * (1 - rate);
    }

    @Override
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    public double getDiscountedPrice() {
        return discountedPrice;
    }

    private String downloadUrl;
    private double fileSizeMB;

    public DigitalProduct(){}

    // Used for JSON too, so a posted product starts at its full price.
    @JsonCreator
    public DigitalProduct(@JsonProperty("id") Long id,
                          @JsonProperty("name") String name,
                          @JsonProperty("price") double price,
                          @JsonProperty("downloadUrl") String downloadUrl,
                          @JsonProperty("fileSizeMB") double fileSizeMB) {
        super(id, name, price);
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
        this.discountedPrice = price;
    }
    public String getDownloadUrl(){
        return downloadUrl;
    }

    public double getFileSizeMB(){
        return fileSizeMB;
    }

    @Override
    public String getSummary(){
        return "Digital: " + getName()
                + " | Download: " + downloadUrl;
    }
}
