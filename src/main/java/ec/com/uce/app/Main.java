package ec.com.uce.app;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ReporteService;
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

        @Override
        public int run(String... args) {

            List<Reporte> lista = new ArrayList<>();

            for (int i = 1; i <= 100000; i++) {
                Reporte reporte = new Reporte();
                reporte.setNombre("Reporte " + i);
                reporte.setDescripcion("Descripción " + i);
                reporte.setTipo("PDF");
                reporte.setFechaGeneracion(LocalDateTime.now());
                reporte.setEstado("GENERADO");

                lista.add(reporte);
            }

            rs.guardarListaReporte(lista);
          //  rs.guardarListaReporteParalelo(lista);

            return 0;
        }

    }

}
