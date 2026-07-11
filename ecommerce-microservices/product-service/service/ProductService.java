@Service
public class ProductService {

    @Autowired

    ProductRepository repository;

    public List<Product> getProducts(){

        return repository.findAll();

    }

}