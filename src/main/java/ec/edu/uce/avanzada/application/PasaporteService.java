package ec.edu.uce.avanzada.application;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PasaporteService {

    @Inject
    private PasaporteRepository pasaporteRepository;

    public void registrar(Pasaporte pasaporte){
        this.pasaporteRepository.create(pasaporte);
    }

    public Optional<Pasaporte> buscar(Integer id){
        return this.pasaporteRepository.read(id);
    }

    public void actualizar(Pasaporte pasaporte){
        this.pasaporteRepository.update(pasaporte);
    }

    public void eliminar(Integer id){
        this.pasaporteRepository.delete(id);
    }
}
