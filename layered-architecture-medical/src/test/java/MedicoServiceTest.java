import co.domain.entities.Medico;
import co.domain.entities.TipoMedico;
import co.domain.repositories.IMedicoRepository;
import co.infrastructure.repository.MedicoRepository;
import co.service.MedicoService;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MedicoServiceTest {

    private MedicoService getService() {
        IMedicoRepository repo = new MedicoRepository();
        return new MedicoService(repo);
    }

    @Test
    void testCrearMedico() {
        MedicoService service = getService();

        Medico medico = new Medico(1000, "Santiago", "Gutierrez", TipoMedico.TERAPISTA, true);

        boolean resultado = service.crearMedico(medico);

        assertTrue(resultado);
    }

    @Test
    void testListarMedicos() {
        MedicoService service = getService();

        service.crearMedico(new Medico(2, "Juan", "Perez", TipoMedico.GENERAL, true));

        List<Medico> lista = service.listarMedicos();

        assertFalse(lista.isEmpty());
    }

    @Test
    void testActualizarMedico() {
        MedicoService service = getService();

        Medico medico = new Medico(3, "Ana", "Lopez", TipoMedico.GENERAL, true);
        service.crearMedico(medico);

        medico.setNombre("Ana Maria");
        service.actualizarMedico(medico);

        List<Medico> lista = service.listarMedicos();

        boolean actualizado = lista.stream()
                .anyMatch(m -> m.getNombre().equals("Ana Maria"));

        assertTrue(actualizado);
    }

    @Test
    void testEliminarMedico() {
        MedicoService service = getService();

        Medico medico = new Medico(4, "Carlos", "Ruiz", TipoMedico.TERAPISTA, true);
        service.crearMedico(medico);

        service.eliminarMedico(4);

        List<Medico> lista = service.listarMedicos();

        boolean existe = lista.stream()
                .anyMatch(m -> m.getId() == 4);

        assertFalse(existe);
    }

    @Test
    void testActualizarMedicoInexistente() {
        MedicoService service = getService();

        Medico medico = new Medico(999, "No", "Existe", TipoMedico.GENERAL, true);

        service.actualizarMedico(medico);

        List<Medico> lista = service.listarMedicos();

        boolean existe = lista.stream()
                .anyMatch(m -> m.getId() == 999);

        assertFalse(existe);
    }
}