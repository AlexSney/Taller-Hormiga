package EvolucionHormigas;

import java.util.ArrayList;
import java.util.List;

public class Hormiga {
    private final int id;
    private Estado estadoActual;
    private final List<String> historialTransiciones;

    public Hormiga(int id) {
        this.id = id;
        this.estadoActual = Estado.L; 
        this.historialTransiciones = new ArrayList<>();
        this.historialTransiciones.add(Estado.L.name());
    }

    public int getId() {
        return id;
    }

    public Estado getEstadoActual() {
        return estadoActual;
    }

    public boolean estaMuerta() {
        return estadoActual == Estado.MUERTA;
    }

    // Procesa el alimento y ejecuta la transición delta
    public void alimentar(Alimento alimento) {
        if (this.estaMuerta()) {
            return; 
        }

        Estado estadoSiguiente = transicion(this.estadoActual, alimento);

        if (estadoSiguiente == Estado.MUERTA) {
            historialTransiciones.add(" -(" + alimento.name() + ")-> " + Estado.MUERTA.getNombre());
            this.estadoActual = Estado.MUERTA;
        } else {
            historialTransiciones.add(" -(" + alimento.name() + ")-> " + estadoSiguiente.name());
            this.estadoActual = estadoSiguiente;
        }
    }

    // Autómata: Función de transición delta (d)
    private Estado transicion(Estado q, Alimento a) {
        switch (q) {
            case L: // Larva
                if (a == Alimento.p) return Estado.H;
                break;

            case H: // Hormiga
                if (a == Alimento.p) return Estado.S;
                if (a == Alimento.c) return Estado.Z;
                if (a == Alimento.h) return Estado.O;
                if (a == Alimento.i) return Estado.G;
                if (a == Alimento.n) return Estado.R;
                break;

            case S: // Soldado
                if (a == Alimento.p) return Estado.S;
                if (a == Alimento.py) return Estado.SS;
                break;

            case Z: // Zángano
                if (a == Alimento.c) return Estado.Z;
                if (a == Alimento.cy) return Estado.ZS;
                break;

            case O: // Obrera
                if (a == Alimento.h) return Estado.O;
                if (a == Alimento.hx) return Estado.OS;
                break;

            case G: // Granjera
                if (a == Alimento.i) return Estado.G;
                if (a == Alimento.ix) return Estado.GS;
                break;

            case R: // Reina
                if (a == Alimento.n) return Estado.R;
                if (a == Alimento.nx) return Estado.RS;
                break;

            case SS: // Super Soldado
                if (a == Alimento.py) return Estado.SS;
                if (a == Alimento.p) return Estado.S;
                break;

            case ZS: // Super Zángano
                if (a == Alimento.cy) return Estado.ZS;
                if (a == Alimento.c) return Estado.Z;
                break;

            case OS: // Super Obrera
                if (a == Alimento.hx) return Estado.OS;
                if (a == Alimento.h) return Estado.O;
                break;

            case GS: // Super Granjera
                if (a == Alimento.ix) return Estado.GS;
                if (a == Alimento.i) return Estado.G;
                break;

            case RS: // Super Reina
                if (a == Alimento.nx) return Estado.RS;
                if (a == Alimento.n) return Estado.R;
                break;

            default:
                return Estado.MUERTA;
        }
        return Estado.MUERTA; // Cualquier otra combinación errónea mata a la hormiga
    }

    public void imprimirReporte() {
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("HORMIGA N° %d:\n", id);
        System.out.print("  [TRANSICIONES]: ");
        System.out.println(String.join("", historialTransiciones));
        System.out.printf("  [ESTADO FINAL]: %s (%s)\n", estadoActual.name(), estadoActual.getNombre());
        
        // Determina si terminó en un estado final o de aceptación (F)
        boolean esAceptacion = estadoActual != Estado.L && estadoActual != Estado.H && estadoActual != Estado.MUERTA;
        System.out.printf("  [ESTADO DE ACEPTACIÓN]: %s\n", esAceptacion ? "SÍ (Madurez / Super)" : "NO (Larva, Hormiga común o Muerta)");
    }
}