package ec.edu.uce.domain.model;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "cuenta_bancaria")    
public class CuentaBancaria {

@Id
@SequenceGenerator(name = "seq_cuenta_generador", sequenceName = "seq_cuenta", allocationSize = 1)
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cuenta_generador")


@Column(name = "cue_id ")
private Integer id;

@Column(name = "cue_numero")
private String numeroCuenta;

@Column(name = "cue_saldo")
private BigDecimal saldo;

@ManyToOne
@JoinColumn(name = "id_cuenta_origen") 
private CuentaBancaria cuentaOrigen;

@ManyToOne
@JoinColumn(name = "id_cuenta_destino") 
private CuentaBancaria cuentaDestino;

public Integer getId() {
    return id;
}

public void setId(Integer id) {
    this.id = id;
}

public String getNumeroCuenta() {
    return numeroCuenta;
}

public void setNumeroCuenta(String numeroCuenta) {
    this.numeroCuenta = numeroCuenta;
}

public BigDecimal getSaldo() {
    return saldo;
}

public void setSaldo(BigDecimal saldo) {
    this.saldo = saldo;
}

public CuentaBancaria getCuentaOrigen() {
    return cuentaOrigen;
}

public void setCuentaOrigen(CuentaBancaria cuentaOrigen) {
    this.cuentaOrigen = cuentaOrigen;
}

public CuentaBancaria getCuentaDestino() {
    return cuentaDestino;
}

public void setCuentaDestino(CuentaBancaria cuentaDestino) {
    this.cuentaDestino = cuentaDestino;
}





}