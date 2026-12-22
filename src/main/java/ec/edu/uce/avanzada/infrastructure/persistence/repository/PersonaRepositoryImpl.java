package ec.edu.uce.avanzada.infrastructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaRepositoryImpl implements PersonaRepository{

    @Inject
    private EntityManager em;

    @Override
    public void create(Persona persona) {
        this.em.persist(persona);
    }

    @Override
    public Optional<Persona> read(Integer id) {
        return Optional.ofNullable(this.em.find(Persona.class, id));
    }

    @Override
    public void update(Persona persona) {
        this.em.merge(persona);
    }

    @Override
    public void delete(Integer id) {
        Persona p = this.em.find(Persona.class, id);
        this.em.remove(p);
    }

}
