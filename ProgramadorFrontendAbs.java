class ProgramadorFrontendAbs extends ProgramadorAbstracto {
    public ProgramadorFrontendAbs(String nombre, int añosExperiencia) {
        super(nombre, añosExperiencia);
    }

    @Override
    public String realizarTarea() {
        return nombre + " (Frontend, " + añosExperiencia + " años): Implementando componentes accesibles y optimizando el rendimiento en el navegador.";
    }
}
