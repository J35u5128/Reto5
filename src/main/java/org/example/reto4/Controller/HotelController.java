package org.example.reto4.Controller;

import org.example.reto4.Entities.Hotel;
import org.example.reto4.Repositories.HotelRepository;
import org.example.reto4.Exceptions.RecursoNoEncontradoException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hoteles")
public class HotelController {

    private final HotelRepository repo;

    public HotelController(HotelRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("hoteles", repo.findAll());
        return "hoteles/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable String id, Model model) {
        Hotel hotel = repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Hotel " + id + " no encontrado"));
        model.addAttribute("hotel", hotel);
        return "hoteles/detalle";
    }

    @GetMapping("/nuevo")
    public String nuevoForm(Model model) {
        model.addAttribute("hotel", new Hotel());
        return "hoteles/formulario";
    }

    @PostMapping("/nuevo")
    public String nuevoSubmit(@Valid @ModelAttribute Hotel hotel, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "hoteles/formulario";
        }
        repo.save(hotel);
        return "redirect:/hoteles";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable String id, Model model) {
        Hotel hotel = repo.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Hotel " + id + " no encontrado"));
        model.addAttribute("hotel", hotel);
        return "hoteles/formulario";
    }

    @PostMapping("/editar/{id}")
    public String editarSubmit(@PathVariable String id, @Valid @ModelAttribute Hotel hotel, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "hoteles/formulario";
        }
        hotel.setId(id);
        repo.save(hotel);
        return "redirect:/hoteles";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        repo.deleteById(id);
        return "redirect:/hoteles";
    }
}
