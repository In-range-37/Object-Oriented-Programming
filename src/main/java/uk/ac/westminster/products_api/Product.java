package uk.ac.westminster.products_api;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

// Product is abstract, so the JSON needs a "type" field to say
// which subclass to create: "digital" or "physical".
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = DigitalProduct.class, name = "digital"),
        @JsonSubTypes.Type(value = PhysicalProduct.class, name = "physical")
})
public abstract class Product {

    private Long id;
    private String name;
    private double price;


    public Product(){}
    public Product(Long id, String name, double price)
    {
        this.id = id;
        this.name = name;
        setPrice(price); // applies the negative-price rule
    }

    public Long getId() {
        return id;
    }
    public double getPrice() {
        return price;
    }
    public String getName() {
        return name;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public abstract String getSummary();
}
