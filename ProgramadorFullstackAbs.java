public class ProgramadorFullstackAbs extends ProgramadorAbstracto {
    public ProgramadorFullstackAbs(String nombre, int añosExperiencia) {
        super(nombre, añosExperiencia);
    }
    
    @Override
    public String realizarTarea() {
        return   nombre + " (Fullstack): Coordinando la comunicación entre cliente y servidor";
    }
}