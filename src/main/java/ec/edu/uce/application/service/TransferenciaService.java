package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class TransferenciaService {

    @Inject
    private TransferenciaRepository transferenciaRepository;

    @Inject
    private CuentaBancariaService cuentaRepository;


    public void guardar(Transferencia transferencia) {
        this.transferenciaRepository.crear(transferencia);
    }

    public Transferencia buscarPorId(Integer id) {
        return this.transferenciaRepository.seleccionarPorId(id);
    }

    public void actualizar(Transferencia transferencia){
        this.transferenciaRepository.actualizar(transferencia);
    }


    @Transactional
    public void realizarTransferencia(CuentaBancaria origen, CuentaBancaria destino, BigDecimal monto) {
        Transferencia trans = new Transferencia();
        trans.setCuentaOrigen(origen);
        trans.setCuentaDestino(destino);
        trans.setMonto(monto);

        this.transferenciaRepository.crear(trans);
 
        System.out.println("¡Transferencia realizada con éxito por " + monto);

    }


}
