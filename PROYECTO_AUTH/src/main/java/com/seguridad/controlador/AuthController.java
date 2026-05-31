package com.seguridad.controlador;

import com.seguridad.modelo.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador REST que expone los endpoints para registro y login.
 * Cumple con el patrón arquitectónico de separación de responsabilidades.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // Simulación de una base de datos en memoria para almacenar usuarios
    // La clave (String) será el usuario, y el valor (String) será la contraseña.
    private final Map<String, String> baseDatosUsuarios = new HashMap<>();

    /**
     * Endpoint para registrar un nuevo usuario en el sistema.
     * @param nuevoUsuario Objeto JSON con las credenciales
     * @return Mensaje de confirmación
     */
    @PostMapping("/registro")
    public String registrarUsuario(@RequestBody Usuario nuevoUsuario) {
        // Se valida que no venga vacío
        if(nuevoUsuario.getUsuario() == null || nuevoUsuario.getContrasena() == null) {
            return "Error: Faltan datos para el registro.";
        }
        
        // Se guarda en la base de datos simulada (HashMap)
        baseDatosUsuarios.put(nuevoUsuario.getUsuario(), nuevoUsuario.getContrasena());
        return "Usuario registrado exitosamente.";
    }

    /**
     * Endpoint para validar el inicio de sesión según el requerimiento de la guía.
     * @param intentoLogin Objeto JSON con las credenciales a validar
     * @return Mensaje de éxito o error en la autenticación
     */
    @PostMapping("/login")
    public String iniciarSesion(@RequestBody Usuario intentoLogin) {
        String usuarioIngresado = intentoLogin.getUsuario();
        String contrasenaIngresada = intentoLogin.getContrasena();

        // Lógica de validación: ¿Existe el usuario y la contraseña coincide?
        if (baseDatosUsuarios.containsKey(usuarioIngresado) && 
            baseDatosUsuarios.get(usuarioIngresado).equals(contrasenaIngresada)) {
            
            return "Autenticación satisfactoria"; // Mensaje exacto exigido en la evidencia
        } else {
            return "Error en la autenticación";   // Mensaje exacto exigido en la evidencia
        }
    }
}