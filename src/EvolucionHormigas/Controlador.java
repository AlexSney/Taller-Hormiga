package EvolucionHormigas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Controlador {
    private final List<Hormiga> colmena;
    private final Scanner scanner;

    public Controlador() {
        this.colmena = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        inicializarColmena();
    }

    private void inicializarColmena() {
        // Creamos la colmena requerida de 10 larvas iniciales
        for (int i = 1; i <= 10; i++) {
            colmena.add(new Hormiga(i));
        }
    }

    public void iniciarSimulacionInteractiva() {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=======================================================");
            System.out.println("        BIENVENIDO AL LABORATORIO DE ENTOMOLOGÍA       ");
            System.out.println("=======================================================");
            System.out.println("1. Ver estado actual de las 10 hormigas");
            System.out.println("2. Alimentar a una hormiga específica");
            System.out.println("3. Ver reporte final del experimento y Salir");
            System.out.print("Seleccione una opción: ");
            
            String opcionInput = scanner.nextLine();
            
            switch (opcionInput) {
                case "1":
                    mostrarEstadoActual();
                    break;
                case "2":
                    alimentarHormigaManual();
                    break;
                case "3":
                    mostrarResultados();
                    salir = true;
                    break;
                default:
                    System.out.println("\n[ERROR] Opción no válida. Intente de nuevo.");
            }
        }
    }

    private void mostrarEstadoActual() {
        System.out.println("\n--- ESTADO ACTUAL DE LA COLMENA ---");
        for (Hormiga h : colmena) {
            System.out.printf("Hormiga #%d | Estado: %s (%s)\n", 
                h.getId(), h.getEstadoActual().name(), h.getEstadoActual().getNombre());
        }
    }

    private void alimentarHormigaManual() {
        System.out.print("\nSeleccione el número de la hormiga a alimentar (1-10): ");
        int numeroHormiga;
        try {
            numeroHormiga = Integer.parseInt(scanner.nextLine());
            if (numeroHormiga < 1 || numeroHormiga > 10) {
                System.out.println("[ERROR] Debe seleccionar una hormiga válida (1-10).");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Entrada inválida. Ingrese un número.");
            return;
        }

        Hormiga hormigaSeleccionada = colmena.get(numeroHormiga - 1);

        if (hormigaSeleccionada.estaMuerta()) {
            System.out.println("\n[AVISO] Esta hormiga ya está MUERTA. No puede alimentarla más.");
            return;
        }

        System.out.println("\n--- MENÚ DE ALIMENTOS DISPONIBLES (ALFABETO DEL AUTÓMATA) ---");
        Alimento[] alimentos = Alimento.values();
        for (int i = 0; i < alimentos.length; i++) {
            System.out.printf("%d. [%s] - %s\n", i + 1, alimentos[i].name(), alimentos[i].getDescripcion());
        }
        System.out.print("Elija el alimento (1-10): ");

        int opcionAlimento;
        try {
            opcionAlimento = Integer.parseInt(scanner.nextLine());
            if (opcionAlimento < 1 || opcionAlimento > alimentos.length) {
                System.out.println("[ERROR] Alimento inválido.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Entrada inválida. Ingrese un número.");
            return;
        }

        Alimento alimentoElegido = alimentos[opcionAlimento - 1];
        Estado estadoAnterior = hormigaSeleccionada.getEstadoActual();

        // Ejecutar alimentación utilizando el autómata
        hormigaSeleccionada.alimentar(alimentoElegido);

        Estado estadoNuevo = hormigaSeleccionada.getEstadoActual();

        System.out.println("\n================ RESULTADO DE LA ACCIÓN ================");
        System.out.printf("Hormiga #%d comió: %s (%s)\n", numeroHormiga, alimentoElegido.name(), alimentoElegido.getDescripcion());
        System.out.printf("Transición: %s ===> %s\n", estadoAnterior.name(), estadoNuevo.name());
        
        if (estadoNuevo == Estado.MUERTA) {
            System.out.println("¡OH NO! Le has dado comida incorrecta a la hormiga y ha MUERTO.");
        } else if (estadoNuevo != estadoAnterior) {
            System.out.printf("¡ÉXITO! La hormiga ha evolucionado/cambiado a: %s\n", estadoNuevo.getNombre());
        } else {
            System.out.println("La hormiga mantiene su estado actual (Lazo de persistencia).");
        }
        System.out.println("=========================================================");
    }

    public void mostrarResultados() {
        System.out.println("\n======================================================================");
        System.out.println("                 REPORTE FINAL DE LA EXPERIMENTACIÓN                  ");
        System.out.println("======================================================================");
        for (Hormiga hormiga : colmena) {
            hormiga.imprimirReporte();
        }
        System.out.println("======================================================================\n");
    }
}