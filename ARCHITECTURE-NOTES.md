# Architecture Notes: Tutorial 9

## Layer audit

- **A: Pass.** No controller references a repository; `ProductController` depends only on `ProductService`.
- **B: Pass.** `ProductService` imports no HTTP classes such as `ResponseEntity` or `HttpStatus`.
- **C: Pass.** Every method in `ProductController` is one line that calls one `ProductService` method, and no controller contains an `if`.
- **D: Pass.** `ProductService` throws `ProductNotFoundException`, and only `GlobalExceptionHandler` turns it into a 404.
- **E: Pass.** The field and constructor parameter in `ProductService` are typed as the `ProductRepository` interface, not `InMemoryProductRepository`.
- **F: Pass.** `src/main/java` contains no `@Autowired` fields, and never creates `ProductService` or `InMemoryProductRepository` with `new`.
- **G: Pass.** The only fields in the controllers, the service and the exception handler are two `private final` collaborators: `productService` and `repository`.

All seven checks passed without any fixes. `HelloController`, `InfoController` and `CustomerController` only return fixed or sample data, so they have no service behind them.

## Architecture rationale

### 1. The architecture

The application uses a three-layer architecture. `ProductController` handles HTTP requests only, `ProductService` holds the rules for finding, adding and deleting products, and `InMemoryProductRepository` stores the data behind the `ProductRepository` interface. Spring connects the layers through constructor injection, so no layer creates the one below it.

### 2. Why it is built this way

Coupling between the business rules and storage is low, because the constructor of `ProductService` asks for the `ProductRepository` interface and never names the class behind it. Cohesion is high because each class has one job: for example, only `GlobalExceptionHandler` turns a `ProductNotFoundException` into a 404 response.

### 3. The evidence

The class diagram (`docs/diagrams/class-diagram.png`) shows the service pointing at the interface, and the sequence diagram (`docs/diagrams/post-sequence.png`) shows `POST /products` passing through every layer in order. `ProductServiceTest` replaces the repository with a Mockito mock, and all seven checks in the layer audit above pass.

### 4. The trade-off

Storage is in memory, which keeps the project focused on object-oriented design. The cost is that added products are lost on restart, and two running copies of the application would not share data. Moving to a database would need a new `ProductRepository` implementation and database mappings for the product classes, but `ProductService` and `ProductController` would stay the same.

## Still to do

1. **Name validation (LO1, Not sure):** `Product` rejects a negative price but accepts a missing or blank name; decide whether it should reject those too. Finish by: 28 December 2026
2. **Discount rule (LO1, Not sure):** `PhysicalProduct.applyDiscount` lowers rates above 0.20 and accepts negative ones, while `DigitalProduct` rejects both; decide whether they should match. Finish by: 29 December 2026
3. **AI-use, sustainability and ethics notes (LO4 and LO5, Missing):** record which AI tools I used, what I asked and what I changed, and write the sustainability and ethics points after Lecture 10. Finish by: 4 January 2027
