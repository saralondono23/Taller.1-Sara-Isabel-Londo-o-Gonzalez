import java.util.ArrayList;
import java.util.List;

public class Controlador {
    public static void main(String[] args) {
      
        demostrarPolimorfismoConInterfaces();
        
    
        demostrarPolimorfismoConAbstractas();
    }
    
    public static void demostrarPolimorfismoConInterfaces() {
        List<Programador> programadores = new ArrayList<>();
        
        programadores.add(new ProgramadorBackend());
        programadores.add(new ProgramadorFrontend());
        programadores.add(new ProgramadorFullstack());
        
        for (Programador programador : programadores) {
            System.out.println(programador.desarrollarSoftware());
        }
    }
    
    public static void demostrarPolimorfismoConAbstractas() {
        List<ProgramadorAbstracto> programadores = new ArrayList<>();
        
        programadores.add(new ProgramadorBackendAbs("Ana García", 5));
        programadores.add(new ProgramadorFrontendAbs("Carlos López", 3));
        programadores.add(new ProgramadorFullstackAbs("María Rodríguez", 4));
        
        for (ProgramadorAbstracto programador : programadores) {
            programador.mostrarInformacion();
            System.out.println(programador.realizarTarea());
            System.out.println();
        }
    }
}
