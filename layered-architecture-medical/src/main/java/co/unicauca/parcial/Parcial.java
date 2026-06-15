package co.unicauca.parcial;

import co.service.MedicoService;
import co.infrastructure.repository.MedicoRepository;
import co.presentation.MedicoFrame;

public class Parcial {
    public static void main(String[] args) {

        MedicoRepository repo = new MedicoRepository();
        MedicoService service = new MedicoService(repo);

        javax.swing.SwingUtilities.invokeLater(() -> {
            new MedicoFrame(service).setVisible(true);
        });
    }
}