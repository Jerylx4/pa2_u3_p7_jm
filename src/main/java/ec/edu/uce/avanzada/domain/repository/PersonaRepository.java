package ec.edu.uce.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Persona;

public interface PersonaRepository {

    void create (Persona persona);
    Optional<Persona> read(Integer id);
    void update (Persona persona);
    void delete(Integer id);

}
