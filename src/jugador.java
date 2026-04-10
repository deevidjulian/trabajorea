public class jugador extends integranteescuela implements entrenable {
    String posicion;

    public jugador(int id, String nombre, String posicion) {
        super(id, nombre);
        this.posicion = posicion;
    }

    @Override
    void cumplirFuncionPrincipal() {
        System.out.println(nombre + " está jugando como " + posicion);
    }

    @Override
    public void realizarCalentamiento() {
        System.out.println(nombre + " calienta antes del partido.");
    }

    @Override
    public void ejecutarEjercicio(String tipo) {
        System.out.println(nombre + " entrena: " + tipo);
    }
}