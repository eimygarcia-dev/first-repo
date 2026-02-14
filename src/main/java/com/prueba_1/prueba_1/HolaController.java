package com.prueba_1.prueba_1;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HolaController {
    @GetMapping("/hola") // Define la ruta URL
    public String saludar() {
        return "¡Hola! El sistema de pedidos de Grandma's Food está vivoooooooooooooooooooooooooooooooo.";
    }
}
