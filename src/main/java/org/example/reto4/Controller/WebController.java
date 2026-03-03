package org.example.reto4.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador web principal de la aplicación.
 * Gestiona las rutas raíz y la página de inicio de sesión.
 * Redirige a la lista de hoteles como página principal tras la autenticación.
 */
@Controller
public class WebController {

    /**
     * Muestra la página de inicio de sesión personalizada.
     * Esta página se configura en {@link org.example.reto4.Security.SecurityConfig}
     * como la página de login por defecto de Spring Security.
     *
     * @return El nombre de la vista {@code login}.
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /**
     * Maneja la ruta raíz de la aplicación.
     * Redirige automáticamente al listado de hoteles, que es la página principal
     * de la aplicación una vez autenticado el usuario.
     *
     * @return Redirección HTTP a la ruta {@code /hoteles}.
     */
    @GetMapping("/")
    public String index() {
        return "redirect:/hoteles";
    }
}
