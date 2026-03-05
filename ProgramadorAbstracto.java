public abstract class ProgramadorAbstracto {
    protected String nombre;
    protected int añosExperiencia;

    public ProgramadorAbstracto(String nombre, int añosExperiencia) {
        this.nombre = nombre;
        this.añosExperiencia = añosExperiencia;
    }

    public String getNombre() {
        return nombre;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre + "    Experiencia: " + añosExperiencia + " años");
    }

    public abstract String realizarTarea();
}