package ec.edu.uce.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "autor")
public class Autor {

@Id
@SequenceGenerator(name ="aut_seq_gen",sequenceName = "seq_gen",allocationSize = 1)
@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "aut_seq_gen")


@Column(name = "aut_id")
private Integer id;

@Column(name="aut_nombre")
private String nombre;

@OneToMany(mappedBy = "autor",cascade = CascadeType.ALL)
private List<Libro> libro;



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

@Override
public String toString() {
    return "Autor [id=" + id + ", nombre=" + nombre + "]";
}

public List<Libro> getLibro() {
    return libro;
}

public void setLibro(List<Libro> libro) {
    this.libro = libro;
}


}
