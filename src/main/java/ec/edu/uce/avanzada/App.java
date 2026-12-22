package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.Optional;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class App implements QuarkusApplication{

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        //Persona sin pasaporte
        Persona p0 = new Persona();
        p0.setCedula("1763995705");
        p0.setNombre("Jeryl Morales");
        personaService.registrar(p0);

        //Persona con pasaporte
        Persona p1 = new Persona();
        p1.setCedula("1789632144");
        p1.setNombre("Fernando Torres");

        Pasaporte p2 = new Pasaporte();
        p2.setFechaEmision(LocalDate.now());
        p2.setNumero("1789654112333677");
        p2.setPersona(p1);
        this.pasaporteService.registrar(p2);

        Optional<Persona> persona = this.personaService.buscarPorId(1);
        persona.ifPresent(System.out::println);

        Optional<Pasaporte> pasaporte = this.pasaporteService.buscar(1);
        pasaporte.ifPresent(System.out::println);

        return 0;
    }

    
}
