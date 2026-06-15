package co.presentation;

import co.domain.entities.Medico;
import co.domain.entities.TipoMedico;
import co.service.MedicoService;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MedicoFrame extends JFrame {

    private JTextField txtId;

    private JTextField txtNombre;
    private JTextField txtApellido;
    private JComboBox<String> cbTipo;
    private JCheckBox chkAtiendeSiempre;
    private final MedicoService service;

    public MedicoFrame(MedicoService service) {
        this.service = service;

        setTitle("CRUD Médicos");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponets();
    }
    private void initComponets(){
        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));

        panel.add(new JLabel("ID"));
        txtId = new JTextField();
        panel.add(txtId);

        panel.add(new JLabel("Nombre"));
        txtNombre = new JTextField();
        panel.add(txtNombre);

        panel.add(new JLabel("Apellido"));
        txtApellido = new JTextField();
        panel.add(txtApellido);

        panel.add(new JLabel("Tipo"));
        cbTipo = new JComboBox<>(new String[]{"TERAPISTA", "GENERAL"});
        panel.add(cbTipo);

        panel.add(new JLabel("¿Atiende Siempre?"));
        chkAtiendeSiempre = new JCheckBox();
        panel.add(chkAtiendeSiempre);

        JButton btnCrear = new JButton("Crear");
        JButton btnListar = new JButton("Listar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");

        panel.add(btnCrear);
        panel.add(btnListar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);

        add(panel);

        btnCrear.addActionListener(e -> {
            Medico m = getMedico();
            service.crearMedico(m);
            System.out.println("Medico creado: " + m.getNombre());
        });

        btnListar.addActionListener(e -> {
            List<Medico> medicos = service.listarMedicos();
            for (Medico medico : medicos) {
                System.out.println(
                    medico.getId() + " - " +
                    medico.getNombre() + " " +
                    medico.getApellido() + " - " +
                    medico.getTipo() + " - " +
                    medico.getAtiendeSiempre()
                );
            }
        });

        btnActualizar.addActionListener(e -> {
            Medico m = getMedico();
            service.actualizarMedico(m);
            System.out.println("Medico actualizado");
        });

        btnEliminar.addActionListener(e -> {
            int id = Integer.parseInt(txtId.getText());
            service.eliminarMedico(id);
            System.out.println("Medico eliminado");
        });
    }

    private Medico getMedico() {
        int id = Integer.parseInt(txtId.getText());
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        TipoMedico tipo = TipoMedico.valueOf(cbTipo.getSelectedItem().toString());
        boolean atiende = chkAtiendeSiempre.isSelected();

        return new Medico(id, nombre, apellido, tipo, atiende);
    }
}