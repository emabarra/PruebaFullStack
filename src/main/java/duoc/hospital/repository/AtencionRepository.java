package duoc.hospital.repository;


import duoc.hospital.model.Atencion;
import duoc.hospital.model.Paciente;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

@Repository
public interface AtencionRepository extends JpaRepository<Atencion,Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Atencion a SET a.fecha_atencion = :fecha_atencion, a.hora_atencion = :hora_atencion, a.paciente = :paciente, a.correo = :correo, a.comentario = :comentario WHERE a.id_atencion = :id_atencion")

    int updateAtencion(
            @Param("id_atencion") Integer id_atencion,
            @Param("fecha_atencion") LocalDate fecha_atencion,
            @Param("hora_atencion") LocalTime hora_atencion,
            @Param("paciente") Paciente paciente,
            @Param("correo") String correo,
            @Param("comentario") String comentario

            );

    List<Atencion> correo(String correo);
}
