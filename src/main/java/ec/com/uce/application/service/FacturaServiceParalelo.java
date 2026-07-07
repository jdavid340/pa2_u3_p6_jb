package ec.com.uce.application.service;

import java.time.LocalDateTime;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.com.uce.application.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl fr;

    @Inject
    private ReporteServiceTarea rstarea;
    @Inject
    private MailServiceTarea mstarea;


    @MedirTiempo
    public void guardar(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre hilo guardar Factura:" + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.fr.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte reporte = new Reporte();
        reporte.setNombre("Reporte de Ventas");
        reporte.setDescripcion("Reporte mensual de ventas");
        reporte.setTipo("PDF");
        reporte.setFechaGeneracion(LocalDateTime.now());
        reporte.setEstado("Generado");
       // ReporteServiceTarea rTarea = new ReporteServiceTarea(reporte);
        
       this.rstarea.setReporte(reporte);
       Future<?> futureReporte = executorService.submit(rstarea);

        Mail mail = new Mail();
        mail.setDestinatario("david@correo.com");
        mail.setRemitente("uni@uce.com");
        mail.setAsunto("Factura Electrónica");
        mail.setMensaje("Se adjunta su factura electrónica.");
        mail.setFechaEnvio(LocalDateTime.now());
        this.mstarea.setMail(mail);

       // MailServiceTarea mTarea = new MailServiceTarea(mail);
        Future<?> futureMail = executorService.submit(mstarea);

        try {
            futureReporte.get();
            futureMail.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }

        executorService.shutdown();

    }

}
