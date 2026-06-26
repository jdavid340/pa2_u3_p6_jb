package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import ec.com.uce.infrastructure.repository.MailRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    @Inject
    private MailRepositoryImpl mr;

    public void guardar(Mail reporte) {
        this.mr.persist(reporte);
    }
    
    public Mail buscarPorId(Integer id){
        return this.mr.findById(id);
    }
}
