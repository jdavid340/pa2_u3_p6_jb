package ec.com.uce.application.service;

import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

import ec.com.uce.application.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaServiceCompletableFuture {

    @Inject
    private FacturaRepositoryImpl fr;

    @Inject
    private ReporteService rs;

    @Inject
    private MailService ms;

    @MedirTiempo
    public void guardar(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre hilo guardar Factura:" + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.fr.persist(factura);

        Reporte reporte = new Reporte();
        reporte.setNombre("Reporte de Ventas");
        reporte.setDescripcion("Reporte mensual de ventas");
        reporte.setTipo("PDF");
        reporte.setFechaGeneracion(LocalDateTime.now());
        reporte.setEstado("Generado");

        Mail mail = new Mail();
        mail.setDestinatario("david@correo.com");
        mail.setRemitente("uni@uce.com");
        mail.setAsunto("Factura Electrónica");
        mail.setMensaje("Se adjunta su factura electrónica.");
        mail.setFechaEnvio(LocalDateTime.now());

        CompletableFuture<Void> completableReporte = CompletableFuture.runAsync(() -> {
            this.rs.guardar(reporte);
        });

        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(() -> {
            this.ms.guardar(mail);
        });

        CompletableFuture.allOf(completableReporte, completableMail).join();

    }

    public Factura buscarPorId(Integer id) {
        return Factura.findById(id);
    }

}
