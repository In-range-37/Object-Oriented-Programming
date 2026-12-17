package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Get all products",
            description = "Returns every product with its full details.")
    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @Operation(summary = "Get a product by ID",
            description = "Returns one product. Responds 404 Not Found "
                    + "if no product has this id.")
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
    @Operation(summary = "Add a new product",
            description = "Set type to digital or physical. Responds 201 Created with "
                    + "the saved product and its new id, or 400 Bad Request if the "
                    + "type is missing or the price is negative.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

//    @GetMapping("/{id}")
//    public Product getById(@PathVariable Long id){
//        return new Product(id, "Laptop", 999.99);
//    }

    @Operation(summary = "Get a summary of every product",
            description = "Returns one line of text per product, not the full details.")
    @GetMapping("/summaries")
    public List<String>getSummaries(){
        return productService.getAllSummaries();
    }

    @Operation(summary = "Delete a product by ID",
            description = "Removes the product and responds 204 No Content. "
                    + "Responds 404 Not Found if no product has this id.")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @Operation(summary = "Search products by name",
            description = "Returns every product whose name contains the given text. "
                    + "The search is case-sensitive. Returns an empty list if nothing matches.")
    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

}
