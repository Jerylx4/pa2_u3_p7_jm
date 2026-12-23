package ec.edu.uce;

import java.time.LocalDate;
import java.util.Optional;

import ec.edu.uce.avanzada.application.BecaService;
import ec.edu.uce.avanzada.application.EstudianteService;
import ec.edu.uce.avanzada.domain.model.Beca;
import ec.edu.uce.avanzada.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class App implements QuarkusApplication {

    @Inject
    private EstudianteService estudianteService;

    @Inject
    private BecaService becaService;

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        // Estudiante sin beca
        Estudiante e0 = new Estudiante();
        e0.setMatricula("UCE-2026-001");
        e0.setNombre("Camila Paredes");
        this.estudianteService.registrar(e0);

        // Estudiante con beca
        Estudiante e1 = new Estudiante();
        e1.setMatricula("UCE-2026-002");
        e1.setNombre("Mateo Andrade");

        Beca b1 = new Beca();
        b1.setCodigo("BEC-IEEE-900");
        b1.setFechaAsignacion(LocalDate.now());
        b1.setEstudiante(e1);
        this.becaService.registrar(b1);

        Optional<Estudiante> estudiante = this.estudianteService.buscarPorId(e0.getId());
        estudiante.ifPresent(System.out::println);

        Optional<Beca> beca = this.becaService.buscar(b1.getId());
        beca.ifPresent(System.out::println);

        return 0;
    }
}