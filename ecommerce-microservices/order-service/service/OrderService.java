@Service
public class OrderService {

    @Autowired

    ProductClient productClient;

    public List<Product> availableProducts(){

        return productClient.getProducts();

    }

}