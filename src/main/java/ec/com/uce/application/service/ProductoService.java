package ec.com.uce.application.service;

import ec.com.uce.application.interceptors.TInterceptor;
import ec.com.uce.domain.model.Producto;
import ec.com.uce.infrastructure.repository.ProductoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepositoryImpl pr;

    @TInterceptor
    public void ejecutarProceso(Producto producto) {

        System.out.println("=== MÉTODO PRINCIPAL ===");
        System.out.println("Hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());

        guardar(producto);
        buscar(1);
        actualizarStock(2, 100);
        eliminar(3);
    }

    @TInterceptor
    public void guardar(Producto producto) {

        System.out.println("=== GUARDAR PRODUCTO ===");
        System.out.println("Hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());

        pr.persist(producto);

    }

    @TInterceptor
    public Producto buscar(Integer id) {

        System.out.println("=== BUSCAR PRODUCTO ===");
        System.out.println("Hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());

        return pr.findById(id);
    }

    @TInterceptor
    public void actualizarStock(Integer id, Integer stock) {

        System.out.println("=== ACTUALIZAR STOCK ===");
        System.out.println("Hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());

        Producto p = pr.findById(id);

        if (p != null) {
            p.setStock(stock);
        }

    }

    @TInterceptor
    public void eliminar(Integer id) {

        System.out.println("=== ELIMINAR PRODUCTO ===");
        System.out.println("Hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());

        Producto p = pr.findById(id);

        if (p != null) {
            pr.delete(p);
        }

    }

}
