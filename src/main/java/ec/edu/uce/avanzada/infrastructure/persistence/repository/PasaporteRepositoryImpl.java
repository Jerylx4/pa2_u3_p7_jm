package ec.edu.uce.avanzada.infrastructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PasaporteRepositoryImpl implements PasaporteRepository{

    @Inject
    private EntityManager em;

    @Override
    public void create(Pasaporte pasaporte) {
        this.em.persist(pasaporte);
    }

    @Override
    public Optional<Pasaporte> read(Integer id) {
        return Optional.ofNullable(this.em.find(Pasaporte.class, id));
    }

    @Override
    public void update(Pasaporte pasaporte) {
        this.em.merge(pasaporte);
    }

    @Override
    public void delete(Integer id) {
        Pasaporte p = this.em.find(Pasaporte.class, id);
        this.em.remove(p);
    }

}
