@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody User user){

        return service.register(user);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody AuthRequest request){

        String token=service.login(request);

        return new AuthResponse(token);
    }

    @PostMapping("/logout")
    public String logout(){

        SecurityContextHolder.clearContext();

        return "Logged Out Successfully";
    }
}