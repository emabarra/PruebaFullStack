package duoc.hospital.repository;

// Importamos la clase Paciente.
// Esto se hace porque este repositorio trabajará con la entidad Paciente.
import duoc.hospital.model.Paciente;

// Importamos JpaRepository.
// JpaRepository nos entrega métodos listos para usar,
// por ejemplo: guardar, buscar, listar y eliminar.
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

// Importamos la anotación @Repository.
// Esta anotación le indica a Spring que esta interfaz pertenece
// a la capa de acceso a datos.
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

// @Repository marca esta interfaz como un repositorio.
// En palabras simples:
// esta parte del programa será la encargada de comunicarse con la base de datos.
@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Integer> {

    // Aquí no escribimos métodos todavía,
    // porque JpaRepository ya nos entrega varios métodos automáticos, como:
    //
    // save()       -> guardar un paciente
    // findAll()    -> listar todos los pacientes
    // findById()   -> buscar un paciente por su id
    // deleteById() -> eliminar un paciente por su id
    //
    // Más adelante, si quieres, aquí también puedes agregar métodos personalizados.
    @Modifying
    @Query("UPDATE Paciente p SET p.run = :run, p.nombre = :nombre, p.apellido = :apellido, p.correo = :correo, p.fechaNacimiento = :fechaNacimiento WHERE p.id = :id")
    void updatePaciente(
            @Param("id") Integer id,
            @Param("run") String run,
            @Param("nombre") String nombre,
            @Param("apellido") String apellido,
            @Param("fechaNacimiento") Date fechaNacimiento,
            @Param("correo") String correo
    );

    List<Paciente> correo(String correo);
}