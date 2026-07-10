package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.interceptors.Auditar;
import ec.com.uce.application.interceptors.MedirTiempo;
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

    @MedirTiempo
    public void guardar(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre hilo guardar ReporteService:" + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        // try {
        //     Thread.sleep(2000);
        // } catch (InterruptedException ex) {
        //     System.getLogger(ReporteService.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        // }
        this.rr.persist(reporte);
    }

    public Reporte buscarPorId(Integer id) {
        return this.rr.findById(id);
    }

    @Auditar
    public void guardarListaReporte(List<Reporte> lista) {
        for (Reporte reporte : lista) {
            guardar(reporte);
        }

    }
    @Auditar
    public void guardarListaReporteParalelo(List<Reporte> lista) {
        lista.parallelStream()
            .forEach(reporte-> this.guardar(reporte));

    }
}
