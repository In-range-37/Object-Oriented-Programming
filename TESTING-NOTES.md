# Testing Notes: Tutorial 8

**What I tested and why:** `DigitalProductTest` covers the price rule and both edges of the 0 to 0.20 discount rule, `ProductServiceTest` covers every public method of `ProductService` including the missing-product cases, and `InMemoryProductRepositoryTest` covers assigning ids, finding and deleting, and the `DigitalProductTest` tests found real bugs: `setPrice` accepted negative prices, `applyDiscount` accepted rates such as -0.01 and 0.21, and a new e-book's discounted price started at 0 instead of its normal price.

**Why the repository is mocked:** `ProductServiceTest` gives `ProductService` a Mockito fake of `ProductRepository`, so a failing test there points at the service's own logic and not at how `InMemoryProductRepository` stores products.

**What coverage showed:** Line coverage of `ProductService` rose from 63% to 100% after I added tests for `findByName` and `getAllSummaries`, but the endpoints in `ProductController`, the 404 response from `GlobalExceptionHandler` and the discount rule in `PhysicalProduct` are still not tested.
