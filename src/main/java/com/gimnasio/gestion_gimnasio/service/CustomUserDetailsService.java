package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Usuario;
import com.gimnasio.gestion_gimnasio.repository.UsuarioRepository;
import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// Adapta la entidad Usuario (con su Rol) al modelo UserDetails que Spring Security
// necesita para autenticar. No modificamos Usuario para que implemente UserDetails
// directamente y así mantenerla como una entidad simple, igual que Producto/Categoria.
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("No existe un usuario con el correo: " + email));

        if (!usuario.getActivo()) {
            throw new UsernameNotFoundException("El usuario está inactivo: " + email);
        }

        String rolConPrefijo = "ROLE_" + usuario.getRol().getNombreRol();

        return new User(
                usuario.getEmail(),
                usuario.getPassword(),
                Collections.singletonList(new org.springframework.security.core.authority.SimpleGrantedAuthority(rolConPrefijo))
        );
    }
}
