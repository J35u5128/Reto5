package org.example.reto4.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Clase de configuración de seguridad de la aplicación.
 * Define las reglas de autorización, la configuración del formulario de inicio
 * de sesión,
 * la gestión de cierre de sesión y los usuarios en memoria con sus respectivos
 * roles.
 *
 * <p>
 * Roles definidos:
 * </p>
 * <ul>
 * <li><b>USER</b>: Puede ver la lista y el detalle de los hoteles.</li>
 * <li><b>ADMIN</b>: Además de los permisos de USER, puede crear, editar y
 * eliminar hoteles.</li>
 * </ul>
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

        /**
         * Configura la cadena de filtros de seguridad HTTP.
         * Define las reglas de autorización para las distintas rutas de la aplicación,
         * la página de login personalizada y el comportamiento del logout.
         *
         * <p>
         * Reglas de acceso:
         * </p>
         * <ul>
         * <li>Recursos estáticos ({@code /css/**, /js/**, /images/**}), {@code /login}
         * y {@code /}: acceso público.</li>
         * <li>{@code /hoteles/nuevo}, {@code /hoteles/editar/**},
         * {@code /hoteles/eliminar/**}: solo rol ADMIN.</li>
         * <li>Cualquier otra petición: requiere autenticación.</li>
         * </ul>
         *
         * @param http El objeto {@link HttpSecurity} para configurar la seguridad web.
         * @return La cadena de filtros de seguridad construida.
         * @throws Exception si ocurre un error durante la configuración.
         */
        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                                                .requestMatchers("/css/**", "/js/**", "/images/**", "/login", "/")
                                                .permitAll()
                                                .requestMatchers("/hoteles/nuevo", "/hoteles/editar/**",
                                                                "/hoteles/eliminar/**")
                                                .hasRole("ADMIN")
                                                .anyRequest().authenticated())
                                .formLogin(formLogin -> formLogin
                                                .loginPage("/login")
                                                .permitAll()
                                                .defaultSuccessUrl("/hoteles", true))
                                .logout(logout -> logout
                                                .permitAll()
                                                .logoutSuccessUrl("/login?logout"));
                return http.build();
        }

        /**
         * Define un servicio de usuarios en memoria con dos usuarios predefinidos.
         * <ul>
         * <li><b>user</b> (contraseña: {@code password}): tiene el rol USER.</li>
         * <li><b>admin</b> (contraseña: {@code admin}): tiene los roles ADMIN y
         * USER.</li>
         * </ul>
         *
         * @return Una instancia de {@link InMemoryUserDetailsManager} con los usuarios
         *         configurados.
         */
        @Bean
        public UserDetailsService userDetailsService() {
                UserDetails user = User.builder()
                                .username("user")
                                .password(passwordEncoder().encode("password"))
                                .roles("USER")
                                .build();
                UserDetails admin = User.builder()
                                .username("admin")
                                .password(passwordEncoder().encode("admin"))
                                .roles("ADMIN", "USER")
                                .build();
                return new InMemoryUserDetailsManager(user, admin);
        }

        /**
         * Define el codificador de contraseñas utilizado por Spring Security.
         * Utiliza {@link BCryptPasswordEncoder} para el hash seguro de las contraseñas.
         *
         * @return Una instancia de {@link BCryptPasswordEncoder}.
         */
        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }
}
