package ec.edu.uce.avanzada.application;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Beca;
import ec.edu.uce.avanzada.domain.repository.BecaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class BecaService {

    @Inject
    private BecaRepository becaRepository;

    public void registrar(Beca beca) {
        this.becaRepository.create(beca);
    }

    public Optional<Beca> buscar(Integer id) {
        return this.becaRepository.read(id);
    }

    public void actualizar(Beca beca) {
        this.becaRepository.update(beca);
    }

    public void eliminar(Integer id) {
        this.becaRepository.delete(id);
    }
}