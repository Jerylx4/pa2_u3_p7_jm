package ec.edu.uce.avanzada.infrastructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Beca;
import ec.edu.uce.avanzada.domain.repository.BecaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class BecaRepositoryImpl implements BecaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void create(Beca beca) {
        this.em.persist(beca);
    }

    @Override
    public Optional<Beca> read(Integer id) {
        return Optional.ofNullable(this.em.find(Beca.class, id));
    }

    @Override
    public void update(Beca beca) {
        this.em.merge(beca);
    }

    @Override
    public void delete(Integer id) {
        Beca b = this.em.find(Beca.class, id);
        if (b != null) {
            this.em.remove(b);
        }
    }
}