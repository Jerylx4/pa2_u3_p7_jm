package ec.edu.uce.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Pasaporte;

public interface PasaporteRepository {

    void create (Pasaporte pasaporte);
    Optional<Pasaporte> read(Integer id);
    void update (Pasaporte pasaporte);
    void delete(Integer id);

}
