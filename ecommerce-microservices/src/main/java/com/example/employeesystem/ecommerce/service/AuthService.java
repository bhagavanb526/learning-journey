@Service
public class AuthService {

    @Autowired
    UserRepository repository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtService jwtService;

    @Autowired
    AuthenticationManager manager;

    public String register(User user){

        user.setPassword(
                encoder.encode(user.getPassword()));

        repository.save(user);

        return "User Registered";
    }

    public String login(AuthRequest request){

        manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()));

        return jwtService.generateToken(
                request.getUsername());
    }
}