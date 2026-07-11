@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    JwtService jwtService;

    @Autowired
    CustomUserDetailsService service;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
            throws ServletException, IOException {

        String header=request.getHeader("Authorization");

        if(header!=null && header.startsWith("Bearer ")){

            String token=header.substring(7);

            String username=jwtService.extractUsername(token);

            UserDetails user=service.loadUserByUsername(username);

            UsernamePasswordAuthenticationToken auth=
                    new UsernamePasswordAuthenticationToken(
                            user,null,user.getAuthorities());

            SecurityContextHolder.getContext()
                    .setAuthentication(auth);
        }

        chain.doFilter(request,response);
    }
}