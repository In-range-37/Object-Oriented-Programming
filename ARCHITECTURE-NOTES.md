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
