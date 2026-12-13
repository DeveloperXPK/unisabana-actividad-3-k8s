package unisabana.actividad3.arqk8s.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {

    @GetMapping("/saludo")
    public Map<String, String> saludo() {
        return Map.of("mensaje", "Chao desde arq-k8s");
    }

    @GetMapping("/saludo/{nombre}")
    public Map<String, String> saludoPersonalizado(@PathVariable String nombre) {
        return Map.of("mensaje", "Hasta luego, tenga buen dia " + nombre + ", desde arq-k8s");
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
