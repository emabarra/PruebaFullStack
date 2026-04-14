package duoc.hospital.service;

import duoc.hospital.model.Atencion;
import duoc.hospital.model.Paciente;
import duoc.hospital.repository.AtencionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

@Service
@Transactional
public class AtencionService {

    @Autowired
    private AtencionRepository atencionRepository;


    public List<Atencion> listarAtencion(){
        return atencionRepository.findAll();
    }

    public Atencion buscarporId(Integer id){
        return atencionRepository.findById(id).get();

    }

    public Atencion guardar(Atencion atencion){
        return atencionRepository.save(atencion);
    }

    public void eliminar (Integer id){
        atencionRepository.deleteById(id);

    }

    @Transactional
    public void editarAtencion(@Param("id_antencion") Integer id_atencion, @Param("fecha_atencion") LocalDate fecha_atencion, @Param("hora_atencion") LocalTime hora_atencion , @Param("paciente")Paciente paciente , @Param("correo") String correo, @Param("comentario") String comentario) throws Exception{
       try{
           atencionRepository.updateAtencion(id_atencion, fecha_atencion, hora_atencion, paciente, correo, comentario);
       } catch (Exception e){
           throw new Exception("Error al editar la atencion");
       }
    }
}

