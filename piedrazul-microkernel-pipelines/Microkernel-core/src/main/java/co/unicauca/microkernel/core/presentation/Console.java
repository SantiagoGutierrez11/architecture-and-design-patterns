package co.unicauca.microkernel.core.presentation;

import co.unicauca.microkernel.common.entities.Appointment;
import co.unicauca.microkernel.common.entities.Report;
import co.unicauca.microkernel.core.business.AppointmentService;
import co.unicauca.microkernel.core.business.ReportService;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author santi
 */
public class Console {
    
    private final AppointmentService appointmentService;
    private final ReportService reportService;
    private final Scanner scanner;
    
    
    public Console(){
        this.appointmentService = new AppointmentService();
        this.reportService = new ReportService();
        this.scanner = new Scanner(System.in);
    }
    public void start(){
        int option;
        System.out.println("Aplicacion de generacion de reportes");
        
        do{
            System.out.println();
            System.out.println("1. Generar Reporte");
            System.out.println("2. Salir.");
            System.out.print("Ingrese opcion: ");
            option = scanner.nextInt();
            scanner.nextLine();
            switch(option){
                case 1 -> handleReporFormat();
            } 
        }while(option != 2);    
        System.out.println("Aplicación terminada");
    }
    public void handleReporFormat(){
        List<Appointment> appointments = appointmentService.getAll();
                System.out.println("Citas: ");

        for (int index = 0; index < appointments.size(); index++) {
            Appointment appointment = appointments.get(index);
            System.out.println((index+1) + ". ID:" + appointment.getId()+ ", Paciente: "
                    + appointment.getNamePatient() + ", Documento Paciente: " + appointment.getDocumentPatient() +
                        ", Doctor: " + appointment.getNameDoctor() + ", Fecha: " + appointment.getDate());
        }
        
        System.out.print("Ingrese el codigo de formato en el que se generara el reporte: ");
        String formatCode = scanner.nextLine();
        
        Report reportEntity = new Report(appointments, formatCode);
        try{
            String report = reportService.generateReportFormat(reportEntity);
            System.out.println("El reporte generado en formato " + formatCode + " es : ");
            System.out.println(report);
        }catch(Exception exception){
            System.out.println("No fue posilbe generar el reporte. " + exception.getMessage());
        }
    }
}
