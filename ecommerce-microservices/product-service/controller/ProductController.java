@RestController

@RequestMapping("/products")

public class ProductController {

    @Autowired

    ProductService service;

    @GetMapping

    public List<Product> getProducts(){

        return service.getProducts();

    }

}