package ec.com.uce.app;

import java.time.LocalDateTime;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.domain.model.Factura;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {
    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private FacturaService fs;

        @Override
        public int run(String... args) {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre hilo main:" + nombreHilo);
            System.out.println("ID: "+Thread.currentThread().threadId());

            Factura factura = new Factura();

            factura.setNumero("1002");
            factura.setRuc("1790001");
            factura.setFecha(LocalDateTime.now());

            this.fs.guardar(factura);

            return 0;
        }

    }
}
