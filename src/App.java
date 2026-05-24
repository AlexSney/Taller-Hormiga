import EvolucionHormigas.Controlador;

public class App {
    public static void main(String[] args) throws Exception {
        // Ejecutamos la versión interactiva
        Controlador simulador = new Controlador();
        simulador.iniciarSimulacionInteractiva();
    }
}