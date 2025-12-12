package org.example.testmosofty.auth;

import org.example.testmosofty.model.User;
import org.example.testmosofty.service.UserService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import java.util.List;
/*
 * JwtFilter : Filtre de sécurité Spring qui s'exécute une seule fois par requête.
 * Il intercepte les requêtes HTTP pour vérifier la présence et la validité d'un token JWT.
 * Si le token est valide, il récupère l'utilisateur correspondant depuis la base de données,
 * crée un objet d'authentification avec son rôle, et le place dans le contexte de sécurité.
 * Cela permet à Spring Security de reconnaître l'utilisateur pour la requête courante.
 */
@Component  // <-- ajoute ceci pour que Spring reconnaisse JwtFilter comme bean
public class JwtFilter extends OncePerRequestFilter {
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserService userService;

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        String header = req.getHeader("Authorization");
        // Routes publiques : on ignore le JWT
        String path = req.getServletPath(); // <-- récupérer le chemin de la requête

        if (path.startsWith("/auth") || path.startsWith("/users")) {
            chain.doFilter(req, res);
            return;
        }
        if (StringUtils.hasText(header) && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            if (jwtUtil.validateToken(token)) {
                String email = jwtUtil.getEmailFromToken(token);
                User u = userService.findByEmail(email).orElse(null);
                if (u != null) {
                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(u, null, List.of(new SimpleGrantedAuthority(u.getRole())));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            }
        }
        chain.doFilter(req, res);
    }
}
