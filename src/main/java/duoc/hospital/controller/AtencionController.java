package duoc.hospital.controller;


import duoc.hospital.model.Atencion;
import duoc.hospital.service.AtencionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/atenciones")
public class AtencionController {

    @Autowired
    private AtencionService atencionServie;

    @GetMapping
    public ResponseEntity<List<Atencion>> listar(){
        List<Atencion> atenciones = atencionServie.listarAtencion();

        if(atenciones.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok((atenciones));
    }

    @PostMapping
    public ResponseEntity <Atencion>agregarAtencion(@RequestBody Atencion atencion ){
        Atencion atencionnueva = atencionServie.guardar(atencion);
        return ResponseEntity.status(HttpStatus.CREATED).body(atencionnueva);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> eliminarAtencion(@PathVariable Integer id){
        try {
            atencionServie.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("editar/{id}")
    public ResponseEntity<String> actualizarAtencion(@PathVariable Integer id, @Valid @RequestBody Atencion atencion){
        try{
            atencionServie.editarAtencion(
                    id,
                    atencion.getFecha_atencion(),
                    atencion.getHora_atencion(),
                    atencion.getPaciente(),
                    atencion.getCorreo(),
                    atencion.getComentario()
            );
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        return  ResponseEntity.ok("Atencion actualizada");
    }
}
