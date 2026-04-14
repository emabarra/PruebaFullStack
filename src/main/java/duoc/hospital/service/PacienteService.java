package duoc.hospital.service;

// Aquí traemos la clase Paciente.
// Es como decir: "quiero usar la ficha del paciente en esta clase".
import duoc.hospital.model.Paciente;

// Aquí traemos el repositorio.
// El repositorio es el que sabe hablar con la base de datos.
import duoc.hospital.repository.PacienteRepository;

// Esta anotación ayuda a que las acciones con la base de datos
// se hagan de forma ordenada y segura.
import jakarta.transaction.Transactional;

// @Autowired sirve para que Spring entregue automáticamente
// el objeto que necesitamos, sin crearlo a mano.
import org.springframework.beans.factory.annotation.Autowired;

// @Service le dice a Spring que esta clase es un servicio.
// Un servicio es una clase que hace tareas y lógica del programa.
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

// List sirve para trabajar con listas.
// En este caso, una lista de pacientes.
import java.util.Date;
import java.util.List;

// @Service = "esta clase trabaja como servicio"
@Service

// @Transactional = "las acciones con la base de datos
// se hacen de forma segura"
@Transactional
public class PacienteService {

    // Aquí guardamos una referencia al repositorio.
    // Gracias a @Autowired, Spring lo conecta solo.
    @Autowired
    private PacienteRepository pacienteRepository;

    // Este método sirve para traer todos los pacientes.
    // Devuelve una lista con todos los pacientes que hay en la base de datos.
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    // Este método busca un paciente usando su id.
    // Ejemplo: buscar el paciente número 1.
    public Paciente buscarPorId(Integer id) {
        return pacienteRepository.findById(id).get();
    }

    // Este método guarda un paciente en la base de datos.
    // También puede servir para actualizarlo.
    public Paciente guardar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    // Este método elimina un paciente usando su id.
    // Ejemplo: borrar el paciente número 3.
    public void eliminar(Integer id) {
        pacienteRepository.deleteById(id);
    }

    @Transactional
    public void editar(@Param("id") Integer id,@Param("run") String run,@Param("nombre") String nombre,@Param("apellido") String apellido,@Param("fechaNacimiento") Date fechaNacimiento,@Param("correo") String correo) throws Exception {
        try{
            pacienteRepository.updatePaciente(id,run, nombre, apellido, fechaNacimiento, correo);

        } catch (Exception e) {
            throw new Exception("Error al editar al Paciente");

        }
    }

} // Fin PacienteService