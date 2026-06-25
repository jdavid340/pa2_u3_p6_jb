package ec.com.uce.application.service;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepositoryImpl fr;

    public void guardar(Factura factura) {
        factura.persist();
       // this.fr.persist(factura);
    }

    public Factura buscarPorId(Integer id) {
        return Factura.findById(id);
    }

}
