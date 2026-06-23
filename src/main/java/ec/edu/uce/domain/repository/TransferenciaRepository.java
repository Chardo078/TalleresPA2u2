package ec.edu.uce.domain.repository;

import java.math.BigDecimal;

import ec.edu.uce.domain.model.Transferencia;

public interface TransferenciaRepository {

    public void crear(Transferencia transferencia);

    public Transferencia seleccionarPorId(Integer id);

    public void actualizar(Transferencia transferencia);

    

}
