package ec.edu.uce.domain.model;

import java.time.LocalDate;

import org.hibernate.annotations.Collate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "asignatura")
public class Asignatura {
    
    public  Asignatura() {
    }
    public Asignatura(Integer codAsignatura, String nombre, String nivel, String numeroCreditos,
            LocalDate fechaCreacion) {
        CodAsignatura = codAsignatura;
        this.nombre = nombre;
        this.nivel = nivel;
        this.numeroCreditos = numeroCreditos;
        this.fechaCreacion = fechaCreacion;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "asignatura_seq")
    @SequenceGenerator(name = "asignatura_seq", sequenceName = "asignatura_seq", allocationSize = 1)
    @Column(name = "asig_codigo")
    private Integer CodAsignatura;

    @Column(name = "asig_nombre")    
    private String nombre;

    @Column(name = "asig_nivel")
    private String nivel;
    @Column(name = "asig_numero_creditos")
    private String numeroCreditos;
    @Column(name = "asig_fecha_creacion")
    private LocalDate fechaCreacion;

    public Integer getCodAsignatura() {
        return CodAsignatura;
    }
    public void setCodAsignatura(Integer codAsignatura) {
        CodAsignatura = codAsignatura;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNivel() {
        return nivel;
    }
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
    public String getNumeroCreditos() {
        return numeroCreditos;
    }
    public void setNumeroCreditos(String numeroCreditos) {
        this.numeroCreditos = numeroCreditos;
    }
    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }
    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    @Override
    public String toString() {
        return "Asignatura [CodAsignatura=" + CodAsignatura + ", nombre=" + nombre + ", nivel=" + nivel
                + ", numeroCreditos=" + numeroCreditos + ", fechaCreacion=" + fechaCreacion + "]";
    }
    
    

}
