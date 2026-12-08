# Design Notes: Tutorial 7

**Modularity:** I applied the Dependency Inversion Principle in `ProductService.java`, whose constructor asks for the `ProductRepository` interface and never names `InMemoryProductRepository`.

**Testability:** Because `ProductService` now receives its repository through its constructor, a test can call `new ProductService(fakeRepository)` with any products it needs and without starting Spring, whereas in Lecture 6 the service always created its own hard-coded list.

**The swap test:** If I moved to a database, I would replace `InMemoryProductRepository.java` with a new class that implements `ProductRepository`, while `ProductService.java` and `ProductController.java` would not change.
