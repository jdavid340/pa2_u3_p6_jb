package ec.com.uce.app;

import java.time.LocalDateTime;

import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {
    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ReporteService rs;

        @Inject
        private MailService ms;

        @Override
        public int run(String... args) {

        Mail mail = new Mail();
        mail.setDestinatario("david@correo.com");
        mail.setRemitente("uni@uce.com");
        mail.setAsunto("Factura Electrónica");
        mail.setMensaje("Se adjunta su factura electrónica.");
        mail.setFechaEnvio(LocalDateTime.now());

        Reporte reporte = new Reporte();
        reporte.setNombre("Reporte de Ventas");
        reporte.setDescripcion("Reporte mensual de ventas");
        reporte.setTipo("PDF");
        reporte.setFechaGeneracion(LocalDateTime.now());
        reporte.setEstado("Generado");

        this.ms.guardar(mail);
        this.rs.guardar(reporte);

            return 0;
        }

    }
}
