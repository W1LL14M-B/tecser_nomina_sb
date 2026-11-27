package com.william.spring.tecser.nomina.tecser_nomina.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.william.spring.tecser.nomina.tecser_nomina.model.Empleado;
import com.william.spring.tecser.nomina.tecser_nomina.model.Usuario;
import com.william.spring.tecser.nomina.tecser_nomina.repository.EmpleadoRepository;
import com.william.spring.tecser.nomina.tecser_nomina.repository.UsuarioRepository;

@RequestMapping("/api")
@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class EmpleadoController {
private static final String REGEX_CORREO = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";

    private final EmpleadoRepository empleadoRepository;
    private final UsuarioRepository usuarioRepository;

    public EmpleadoController(EmpleadoRepository empleadoRepository,
                              UsuarioRepository usuarioRepository) {
        this.empleadoRepository = empleadoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // ---------- EMPLEADOS ----------

    @GetMapping("/empleados")
    public List<Empleado> listar() {
        return empleadoRepository.findAll();
    }

    @PostMapping("/empleados")
    public Empleado guardar(@RequestBody Empleado empleado) {
        empleado.setId(null);
        return empleadoRepository.save(empleado);
    }

    @DeleteMapping("/empleados/{id}")
    public void eliminar(@PathVariable Long id) {
        empleadoRepository.deleteById(id);
    }

    // ---------- AUTENTICACIÓN ----------

    @PostMapping("/registro")
    public ResponseEntity<Usuario> registro(@RequestBody Usuario nuevo) {
        String nombre = nuevo.getNombre();
        String correo = nuevo.getCorreo();

        if (nombre == null || nombre.isBlank()
                || correo == null || !correo.trim().matches(REGEX_CORREO)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();   // 400
        }
        if (usuarioRepository.existsByCorreo(correo.trim())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();      // 409
        }

        nuevo.setId(null);
        nuevo.setNombre(nombre.trim());
        nuevo.setCorreo(correo.trim());
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioRepository.save(nuevo));
    }

    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody Usuario credenciales) {
        String nombre = credenciales.getNombre();
        String correo = credenciales.getCorreo();

        if (nombre == null || nombre.isBlank()
                || correo == null || !correo.trim().matches(REGEX_CORREO)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();  // 401
        }

        return usuarioRepository
                .findByNombreAndCorreo(nombre.trim(), correo.trim())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }
}
 
