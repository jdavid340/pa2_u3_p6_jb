package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;

public class ReporteServiceTarea implements Runnable{

 //   @Inject
    private ReporteService rs;

    private Reporte reporte;

    public ReporteServiceTarea(Reporte reporte,ReporteService rs) {
        this.reporte = reporte;
        this.rs=rs;
    }

    @Override
    public void run() {
        this.rs.guardar(this.reporte);
    }

}
