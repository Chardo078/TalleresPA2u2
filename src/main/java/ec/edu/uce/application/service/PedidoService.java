package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Pedido;
import ec.edu.uce.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService {

@Inject
private PedidoRepository pedidoRepository;

public void guardar(Pedido pedido){

    this.pedidoRepository.crear(pedido);

}
    
}
