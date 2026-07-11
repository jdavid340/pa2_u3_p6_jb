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

            String[] marcas = {
                "Toyota", "Mazda", "Chevrolet", "Hyundai", "Kia",
                "Nissan", "Honda", "Ford", "Volkswagen", "Suzuki"
            };

            String[] modelos = {
                "Corolla", "CX-5", "Spark", "Accent", "Rio",
                "Sentra", "Civic", "Focus", "Jetta", "Swift"
            };

            for (int i = 1; i <= 500000; i++) {
                Carro carro = new Carro();

                carro.setPlaca(String.format("ABC-%06d", i));

                int indice = i % marcas.length;
                carro.setMarca(marcas[indice]);
                carro.setModelo(modelos[indice]);

                carro.setAnio(2000 + (i % 25));
                carro.setFechaRegistro(LocalDate.now());

                lista.add(carro);
            }

        //   cs.crearListaCarro(lista);
            cs.crearListaCarroParalelo(lista);

            return 0;
        }
    }
}


