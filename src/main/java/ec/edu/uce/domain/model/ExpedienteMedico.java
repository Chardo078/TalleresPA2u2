package ec.edu.uce.domain.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "expediente")
public class ExpedienteMedico {
    @Id
    @SequenceGenerator(name = "seq_exp_gen", sequenceName = "seq_exp", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_exp_gen")

    @Column(name = "exp_id")
    private Integer id;

    @Column(name = "exp_pesoKg")
    private String pesoKg;

    @Column(name = "exp_estatura")
    private String estatura;

    @Column(name = "exp_sanguineo")
    private String grupoSanguineo;

    @OneToOne(cascade= CascadeType.PERSIST)
    @JoinColumn(name = "exp_pac")
    private Paciente paciente;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(String pesoKg) {
        this.pesoKg = pesoKg;
    }

    public String getEstatura() {
        return estatura;
    }

    public void setEstatura(String estatura) {
        this.estatura = estatura;
    }

    public String getGrupoSanguineo() {
        return grupoSanguineo;
    }

    public void setGrupoSanguineo(String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }

    @Override
    public String toString() {
        return "ExpedienteMedico [id=" + id + ", pesoKg=" + pesoKg + ", estatura=" + estatura + ", grupoSanguineo="
                + grupoSanguineo + "]";
    }

}
