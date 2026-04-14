package duoc.hospital.controller;

import duoc.hospital.model.Paciente;
import duoc.hospital.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


// Importamos la clase Paciente.
// Es como traer el "molde" del paciente para poder usarlo aquí.
import duoc.hospital.model.Paciente;

// Importamos el servicio.
// El servicio es el que hace el trabajo y conversa con el repositorio.
import duoc.hospital.service.PacienteService;

// @Autowired sirve para que Spring entregue automáticamente
// el objeto que necesitamos usar.
import org.springframework.beans.factory.annotation.Autowired;

// ResponseEntity sirve para devolver respuestas HTTP completas.
// Por ejemplo: respuesta OK, sin contenido, error, etc.
import org.springframework.http.ResponseEntity;

// @GetMapping se usa para indicar que este método responderá
// a una petición GET.
import org.springframework.web.bind.annotation.*;

// @RequestMapping sirve para definir la ruta base del controlador.

// @RestController le dice a Spring que esta clase será un controlador REST.
// O sea, responderá con datos, normalmente en formato JSON.

// Importamos List porque vamos a trabajar con una lista de pacientes.
import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

// @RestController = "esta clase atenderá peticiones web y devolverá datos"
@RestController

// Aquí definimos la ruta base.
// Entonces este controlador trabajará con la URL:
// http://localhost:8080/api/v1/pacientes
@RequestMapping("/api/v1/pacientes")
public class PacienteController {

    // Aquí Spring inyecta automáticamente el servicio.
    // Así no tenemos que crearlo manualmente.
    @Autowired
    private PacienteService pacienteService;

    // @GetMapping sin ruta adicional significa que este método
    // responderá cuando alguien haga GET a:
    // /api/v1/pacientes
    @GetMapping
    public ResponseEntity<List<Paciente>> listar() {

        // Le pedimos al servicio que traiga todos los pacientes.
        List<Paciente> pacientes = pacienteService.listarTodos();

        // Si la lista viene vacía, devolvemos una respuesta sin contenido.
        // Esto corresponde al estado HTTP 204.
        if (pacientes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        // Si sí hay pacientes, devolvemos la lista con estado OK (200).
        return ResponseEntity.ok(pacientes);
    }

    @PostMapping
    public String agregarPaciente(@Valid @RequestBody Paciente paciente){
        pacienteService.guardar(paciente);
        return "Paciente agregado correctamente";
    }

    @DeleteMapping("{id}") //
    public void eliminar(@PathVariable Integer id) {
        pacienteService.eliminar(id);
    } //

    @PutMapping("editar/{id}")
    public ResponseEntity<String> actualizar(@PathVariable Integer id, @Valid @RequestBody Paciente paciente){
        try{pacienteService.editar(
                id,
                paciente.getRun(),
                paciente.getNombre(),
                paciente.getApellido(),
                paciente.getFechaNacimiento(),
                paciente.getCorreo()
        );} catch (Exception e){
            System.out.println(e.getMessage());
        }

        return ResponseEntity.ok("Paciente actualizado");
    }




} // Fin PacienteController