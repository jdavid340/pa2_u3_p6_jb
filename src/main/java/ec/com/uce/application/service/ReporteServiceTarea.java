package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class ReporteServiceTarea implements Runnable{

    @Inject
    private ReporteService rs;

    private Reporte reporte;


    @Override
    public void run() {
        this.rs.guardar(this.reporte);
    }

    public void setReporte(Reporte reporte) {
        this.reporte = reporte;
    }

}
