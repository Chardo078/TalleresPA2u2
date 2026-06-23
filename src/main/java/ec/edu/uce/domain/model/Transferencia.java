package ec.edu.uce.domain.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "transferencia")
public class Transferencia {

    @Id
    @SequenceGenerator(name = "seq_transferencia_generador", sequenceName = "seq_transferencia", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_transferencia_generador")

    @Column(name = "trans_id")
    private Integer id;

    @Column(name = "trans_monto")
    private BigDecimal monto;

    @ManyToOne
    @JoinColumn(name = "trans_cuenta_origen")
    private CuentaBancaria cuentaOrigen;

    @ManyToOne
    @JoinColumn(name = "trans_cuenta_destino")
    private CuentaBancaria cuentaDestino;


    


    public Integer getId() {
        return id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public BigDecimal getMonto() {
        return monto;
    }


    public void setMonto(BigDecimal monto) {
        this.monto = monto;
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
