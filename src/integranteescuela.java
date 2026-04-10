public abstract class integranteescuela {
    protected int id;
    protected String nombre;

    public integranteescuela(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    void registrarAsistencia() {
        System.out.println(nombre + " ha registrado asistencia.");
    }

    abstract void cumplirFuncionPrincipal();
}
