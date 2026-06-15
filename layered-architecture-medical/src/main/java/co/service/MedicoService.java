package co.service;

import co.domain.entities.Medico;
import co.domain.repositories.IMedicoRepository;
import java.util.List;

public class MedicoService {
    private final IMedicoRepository repository;
    

    public MedicoService(IMedicoRepository repository) {
        this.repository = repository;
    }

    public Boolean crearMedico(Medico medico) {
        return repository.save(medico);
    }

    public List<Medico> listarMedicos() {
        return repository.findAll();
    }

    public Medico actualizarMedico(Medico medico) {
        repository.update(medico);
        return medico;
    }

    public int eliminarMedico(int id) {
        repository.delete(id);
        return id;
    }
}