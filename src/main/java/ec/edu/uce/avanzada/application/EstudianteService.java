package ec.edu.uce.avanzada.application;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Estudiante;
import ec.edu.uce.avanzada.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public void registrar(Estudiante estudiante) {
        this.estudianteRepository.create(estudiante);
    }

    public Optional<Estudiante> buscarPorId(Integer id) {
        return this.estudianteRepository.read(id);
    }

    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.update(estudiante);
    }

    public void eliminar(Integer id) {
        this.estudianteRepository.delete(id);
    }
}