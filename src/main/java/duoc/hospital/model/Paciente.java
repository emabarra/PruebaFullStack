package duoc.hospital.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity //La clase Paciente se convertira en una tabla
@Table //indica que esta clase sera una tabla usando los datos de paciente
@Data //Crea automaticamente los getter & setter
@AllArgsConstructor //todos los argumentos del constructor
@NoArgsConstructor
public class Paciente {
    //Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, length = 13, nullable = false)
    private String run;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(nullable = true)
    private Date fechaNacimiento;

    @Column(nullable = false)
    private String correo;

} //Fin clase Paciente
