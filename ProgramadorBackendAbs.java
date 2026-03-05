public class ProgramadorBackendAbs extends ProgramadorAbstracto {

    public ProgramadorBackendAbs(String nombre, int añosExperiencia) {
        super(nombre, añosExperiencia);
    }

    @Override
    public String realizarTarea() {
        return nombre + " Backend, " + añosExperiencia + " años: Diseñando microservicios y asegurando la escalabilidad.";
    }
}