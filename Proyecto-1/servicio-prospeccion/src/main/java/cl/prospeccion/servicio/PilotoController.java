package cl.prospeccion.servicio;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pilotos")
public class PilotoController {

    private final RegistroPilotos registro;

    public PilotoController(RegistroPilotos registro) {
        this.registro = registro;
    }

    @PostMapping
    public ResponseEntity<Piloto> registrar(@RequestBody SolicitudPiloto solicitud) {
        return ResponseEntity.status(HttpStatus.CREATED).body(registro.registrar(solicitud));
    }

    @GetMapping
    public List<Piloto> listar() {
        return registro.listar();
    }
}
