package ec.edu.uce.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Beca;

public interface BecaRepository {

    public void create(Beca beca);
    public Optional<Beca> read(Integer id);
    public void update(Beca beca);
    public void delete(Integer id);
}