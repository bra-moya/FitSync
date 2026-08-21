package com.gimnasio.gestion_gimnasio.config;

import com.gimnasio.gestion_gimnasio.model.Membresia;
import com.gimnasio.gestion_gimnasio.model.Rol;
import com.gimnasio.gestion_gimnasio.model.Usuario;
import com.gimnasio.gestion_gimnasio.repository.MembresiaRepository;
import com.gimnasio.gestion_gimnasio.repository.RolRepository;
import com.gimnasio.gestion_gimnasio.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// Siembra datos base (roles, usuario admin de prueba, planes de membresia) si no existen todavia.
// Se ejecuta una sola vez al arrancar la aplicacion; es idempotente (verifica antes de insertar).
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private MembresiaRepository membresiaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Rol rolAdmin = rolRepository.findByNombreRol("ADMIN")
                .orElseGet(() -> rolRepository.save(new Rol("ADMIN")));
        rolRepository.findByNombreRol("CLIENTE")
                .orElseGet(() -> rolRepository.save(new Rol("CLIENTE")));

        if (usuarioRepository.findByEmail("admin@fitsync.com").isEmpty()) {
            Usuario admin = new Usuario(
                    "Administrador FitSync",
                    "admin@fitsync.com",
                    passwordEncoder.encode("admin123"),
                    rolAdmin
            );
            usuarioRepository.save(admin);
        }

        if (membresiaRepository.count() == 0) {
            membresiaRepository.save(new Membresia("Mensual", "Acceso al gimnasio durante un mes", 30000.0, 30));
            membresiaRepository.save(new Membresia("Trimestral", "Acceso al gimnasio durante tres meses", 80000.0, 90));
            membresiaRepository.save(new Membresia("Anual", "Acceso al gimnasio durante un año", 280000.0, 365));
        }
    }
}
