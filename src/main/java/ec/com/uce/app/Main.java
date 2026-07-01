package ec.com.uce.app;

import java.math.BigDecimal;

import ec.com.uce.application.service.ProductoService;
import ec.com.uce.domain.model.Producto;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ProductoService ps;

        @Override
        public int run(String... args) {

            Producto producto = new Producto();
            producto.setNombre("Laptop");
            producto.setPrecio(new BigDecimal("1200.50"));
            producto.setStock(10);

            this.ps.ejecutarProceso(producto);

            return 0;
        }

    }
}
