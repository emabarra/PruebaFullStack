package duoc.hospital.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Atencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_atencion;

    @Column(nullable = false)
    private LocalDate fecha_atencion;

    @Column(nullable = false)
    private LocalTime hora_atencion;

    @ManyToOne
    @JoinColumn(name= "id", referencedColumnName = "id")
    private Paciente paciente;

    @Column(nullable = false)
    private String correo;

    @Column(nullable = true)
    private String comentario;

}
