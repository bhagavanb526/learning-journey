@FeignClient(name="PRODUCT-SERVICE")

public interface ProductClient {

    @GetMapping("/products")

    List<Product> getProducts();

}