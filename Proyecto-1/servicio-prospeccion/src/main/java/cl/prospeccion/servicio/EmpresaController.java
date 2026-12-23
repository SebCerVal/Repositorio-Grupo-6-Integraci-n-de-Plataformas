package cl.prospeccion.servicio;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {

    private final RegistroEmpresas registro;

    public EmpresaController(RegistroEmpresas registro) {
        this.registro = registro;
    }

    @PostMapping
    public ResponseEntity<Empresa> registrar(@RequestBody SolicitudRegistro solicitud) {
        RegistroEmpresas.Resultado resultado = registro.registrar(solicitud);
        HttpStatus estado = resultado.nueva() ? HttpStatus.CREATED : HttpStatus.OK;
        return ResponseEntity.status(estado).body(resultado.empresa());
    }

    @GetMapping
    public List<Empresa> listar() {
        return registro.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empresa> ver(@PathVariable("id") String id) {
        return registro.buscar(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
