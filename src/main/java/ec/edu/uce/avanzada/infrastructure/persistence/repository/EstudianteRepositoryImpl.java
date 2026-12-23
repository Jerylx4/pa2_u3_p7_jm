package ec.edu.uce.avanzada.infrastructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Estudiante;
import ec.edu.uce.avanzada.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {

    @Inject
    private EntityManager em;

    @Override
    public void create(Estudiante estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public Optional<Estudiante> read(Integer id) {
        return Optional.ofNullable(this.em.find(Estudiante.class, id));
    }

    @Override
    public void update(Estudiante estudiante) {
        this.em.merge(estudiante);
    }

    @Override
    public void delete(Integer id) {
        Estudiante e = this.em.find(Estudiante.class, id);
        if (e != null) {
            this.em.remove(e);
        }
    }
}