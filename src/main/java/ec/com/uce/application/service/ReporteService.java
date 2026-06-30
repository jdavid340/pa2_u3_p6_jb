package ec.com.uce.application.service;

import ec.com.uce.application.interceptors.TInterceptor;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl rr;

    @TInterceptor
    public void guardar(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre hilo guardar ReporteService:" + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.rr.persist(reporte);
    }

    public Reporte buscarPorId(Integer id) {
        return this.rr.findById(id);
    }
}
