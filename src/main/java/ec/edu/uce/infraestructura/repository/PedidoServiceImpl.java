package ec.edu.uce.infraestructura.repository;

import javax.swing.text.html.parser.Entity;

import ec.edu.uce.domain.model.Pedido;
import ec.edu.uce.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class PedidoServiceImpl implements PedidoRepository {


    @Inject
     private EntityManager em;

    @Override
    public void crear(Pedido pedido) {
        this.em.persist(pedido);    
    }

     
}
