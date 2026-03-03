package org.example.reto4.Controller;

import org.example.reto4.Entities.Hotel;
import org.example.reto4.Repositories.HotelRepository;
import org.example.reto4.Exceptions.RecursoNoEncontradoException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador web para la gestión de hoteles mediante vistas Thymeleaf.
 * Proporciona endpoints para listar, ver detalle, crear, editar y eliminar
 * hoteles.
 * Las operaciones de creación, edición y eliminación están restringidas al rol
 * ADMIN
 * mediante la configuración de seguridad.
 *
 * @see Hotel
 * @see HotelRepository
 */
@Controller
@RequestMapping("/hoteles")
public class HotelController {

    /** Repositorio para las operaciones CRUD de hoteles en MongoDB. */
    private final HotelRepository repo;

    /**
     * Constructor para la inyección de dependencias del repositorio de hoteles.
     *
     * @param repo El repositorio de hoteles utilizado para acceder a la base de
     *             datos.
     */
    public HotelController(HotelRepository repo) {
        this.repo = repo;
    }

    /**
     * Muestra la lista de todos los hoteles disponibles.
     * Recupera todos los hoteles de la base de datos y los pasa a la vista.
     *
     * @param model El modelo de Spring MVC para pasar datos a la vista.
     * @return El nombre de la vista {@code hoteles/lista}.
     */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("hoteles", repo.findAll());
        return "hoteles/lista";
    }

    /**
     * Muestra los detalles de un hotel específico.
     *
     * @param id    El identificador único del hotel a mostrar.
     * @param model El modelo de Spring MVC para pasar datos a la vista.
     * @return El nombre de la vista {@code hoteles/detalle}.
     * @throws RecursoNoEncontradoException si no se encuentra un hotel con el ID
     *                                      proporcionado.
     */
    @GetMapping("/{id}")
    public String detalle(@PathVariable String id, Model model) {
        Hotel hotel = repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Hotel " + id + " no encontrado"));
        model.addAttribute("hotel", hotel);
        return "hoteles/detalle";
    }

    /**
     * Muestra el formulario para crear un nuevo hotel.
     * Inicializa un objeto {@link Hotel} vacío y lo pasa al formulario.
     *
     * @param model El modelo de Spring MVC para pasar datos a la vista.
     * @return El nombre de la vista {@code hoteles/formulario}.
     */
    @GetMapping("/nuevo")
    public String nuevoForm(Model model) {
        model.addAttribute("hotel", new Hotel());
        return "hoteles/formulario";
    }

    /**
     * Procesa el envío del formulario de creación de un nuevo hotel.
     * Valida los datos del hotel y, si son correctos, lo guarda en la base de
     * datos.
     *
     * @param hotel         El objeto {@link Hotel} con los datos del formulario,
     *                      validado con {@code @Valid}.
     * @param bindingResult El resultado de la validación del formulario.
     * @return Redirección a la lista de hoteles si se guarda correctamente,
     *         o la vista del formulario si hay errores de validación.
     */
    @PostMapping("/nuevo")
    public String nuevoSubmit(@Valid @ModelAttribute Hotel hotel, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "hoteles/formulario";
        }
        repo.save(hotel);
        return "redirect:/hoteles";
    }

    /**
     * Muestra el formulario de edición para un hotel existente.
     * Carga los datos del hotel desde la base de datos y los pasa al formulario.
     *
     * @param id    El identificador único del hotel a editar.
     * @param model El modelo de Spring MVC para pasar datos a la vista.
     * @return El nombre de la vista {@code hoteles/formulario} con los datos
     *         precargados.
     * @throws RecursoNoEncontradoException si no se encuentra un hotel con el ID
     *                                      proporcionado.
     */
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable String id, Model model) {
        Hotel hotel = repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Hotel " + id + " no encontrado"));
        model.addAttribute("hotel", hotel);
        return "hoteles/formulario";
    }

    /**
     * Procesa el envío del formulario de edición de un hotel existente.
     * Valida los datos actualizados y, si son correctos, actualiza el hotel en la
     * base de datos.
     *
     * @param id            El identificador único del hotel que se está editando.
     * @param hotel         El objeto {@link Hotel} con los datos actualizados del
     *                      formulario.
     * @param bindingResult El resultado de la validación del formulario.
     * @return Redirección a la lista de hoteles si se actualiza correctamente,
     *         o la vista del formulario si hay errores de validación.
     */
    @PostMapping("/editar/{id}")
    public String editarSubmit(@PathVariable String id, @Valid @ModelAttribute Hotel hotel,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "hoteles/formulario";
        }
        hotel.setId(id);
        repo.save(hotel);
        return "redirect:/hoteles";
    }

    /**
     * Elimina un hotel de la base de datos por su ID.
     *
     * @param id El identificador único del hotel a eliminar.
     * @return Redirección a la lista de hoteles después de la eliminación.
     */
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        repo.deleteById(id);
        return "redirect:/hoteles";
    }
}
