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
@RequestMapping("/api/oportunidades")
public class OportunidadController {

    private final RegistroOportunidades registro;

    public OportunidadController(RegistroOportunidades registro) {
        this.registro = registro;
    }

    @PostMapping
    public ResponseEntity<Oportunidad> registrar(@RequestBody SolicitudOportunidad solicitud) {
        return ResponseEntity.status(HttpStatus.CREATED).body(registro.registrar(solicitud));
    }

    @GetMapping
    public List<Oportunidad> listar() {
        return registro.listar();
    }
}
