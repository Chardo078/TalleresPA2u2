package ec.edu.uce.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesor")

@NamedQueries({

@NamedQuery(name="Profesor.buscarPorNombre",query="SELECT p FROM Profesor p WHERE p.nombre = :nombre"),
@NamedQuery(name="Profesor.buscarPorGenero",query ="SELECT p FROM Profesor p WHERE p.genero = :genero" ),   
@NamedQuery(name="Profesor.listarTodos",query = "SELECT p From Profesor p") 
        
    })


public class Profesor {

    @Id
    @SequenceGenerator(name = "seq_profesor_generator", sequenceName = "seq_profesor", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_profesor_generator")
    @Column(name = "prof_id")
    private Integer id;

    @Column(name = "prof_nombre")
    private String nombre;

    @Column(name = "prof_apellido")
    private String apellido;

    @Column(name = "prof_genero")
    private String genero;

    @Column(name = "prof_fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "prof_materia")
    private String materia;

    @Column(name = "prof_titulo")
    private String titulo;

    @Column(name = "prof_telefono")
    private String telefono;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Profesor [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido + ", genero=" + genero
                + ", fechaNacimiento=" + fechaNacimiento + ", materia=" + materia + ", titulo=" + titulo + ", telefono="
                + telefono + "]";
    }

}
