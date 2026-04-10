public class Main {
    public static void main(String[] args) {

        jugador miJugador = new jugador(1, "Carlos", "Delantero");

       //metodos
        miJugador.registrarAsistencia(); // Método de la clase abstracta
        miJugador.realizarCalentamiento(); // Método de la interfaz
        miJugador.cumplirFuncionPrincipal(); // Método abstracto implementado
    }
}