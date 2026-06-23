package ec.edu.uce.application.service;

import java.math.BigDecimal;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CuentaBancariaService {

    @Inject
    private CuentaBancariaRepository cuentaBancariaRepository;

    public void guardar(CuentaBancaria cuentaBancaria) {
        this.cuentaBancariaRepository.crear(cuentaBancaria);
    }

    public CuentaBancaria buscarPorId(Integer id) {
        return this.cuentaBancariaRepository.seleccionarPorId(id);
    }

    public void actualizar(CuentaBancaria origen , CuentaBancaria destino, BigDecimal monto) {
       
         if (origen.getSaldo().compareTo(monto) < 0) {
            throw new IllegalArgumentException("Saldo insuficiente en la cuenta de origen.");
        }
 
        origen.setSaldo(origen.getSaldo().subtract(monto));
        destino.setSaldo(destino.getSaldo().add(monto));
 
        cuentaBancariaRepository.actualizar(origen);
        cuentaBancariaRepository.actualizar(destino);
    }

}
