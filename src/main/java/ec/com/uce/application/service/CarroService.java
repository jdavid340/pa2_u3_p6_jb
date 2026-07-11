package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.interceptors.Auditar;
import ec.com.uce.domain.model.Carro;
import ec.com.uce.infrastructure.repository.CarroRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CarroService {

    @Inject
    private CarroRepositoryImpl cr;

    public void crearCarro(Carro carro){
        this.cr.persist(carro);
    }

    @Auditar
    public void crearListaCarro(List<Carro> carros) {
        for (Carro carro : carros) {
            this.cr.persist(carro);
        }
    }

    @Auditar
    public void crearListaCarroParalelo(List<Carro> carros) {
        carros.parallelStream().forEach(carro -> this.crearCarro(carro));
    }
}
