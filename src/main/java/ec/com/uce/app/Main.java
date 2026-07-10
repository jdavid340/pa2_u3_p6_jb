package ec.com.uce.app;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.CarroService;
import ec.com.uce.domain.model.Carro;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private CarroService cs;

        @Override
        public int run(String... args) {

            List<Carro> lista = new ArrayList<>();

            for (int i = 1; i <= 500; i++) {
                Carro carro = new Carro();
                carro.setPlaca(String.format("ABC-%04d", i)); 
                carro.setMarca("Toyota");
                carro.setModelo("Corolla");
                carro.setAnio(2000 + (i % 25)); 
                carro.setFechaRegistro(LocalDate.now());

                lista.add(carro);
            }

            cs.crearListaCarro(lista);

            return 0;
        }
    }
}
