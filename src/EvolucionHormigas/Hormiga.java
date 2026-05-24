package EvolucionHormigas;

import java.util.ArrayList;
import java.util.List;

public class Hormiga {
    private final int id;
    private Estado estadoActual;
    private final List<String> historialTransiciones;

    // Matriz de transición del autómata (13 estados x 10 alimentos)
    private static final int[][] MATRIZ_TRANSICION = new int[13][10];

    static {
        // Por defecto, cualquier combinación incorrecta lleva a MUERTA (ID 12)
        for (int i = 0; i < 13; i++) {
            for (int j = 0; j < 10; j++) {
                MATRIZ_TRANSICION[i][j] = Estado.MUERTA.getId();
            }
        }

        // delta(L, p) = H
        MATRIZ_TRANSICION[Estado.L.getId()][Alimento.p.getId()] = Estado.H.getId();

        // Especializaciones: delta(H, alimento) -> adulto
        MATRIZ_TRANSICION[Estado.H.getId()][Alimento.p.getId()] = Estado.S.getId();
        MATRIZ_TRANSICION[Estado.H.getId()][Alimento.c.getId()] = Estado.Z.getId();
        MATRIZ_TRANSICION[Estado.H.getId()][Alimento.h.getId()] = Estado.O.getId();
        MATRIZ_TRANSICION[Estado.H.getId()][Alimento.i.getId()] = Estado.G.getId();
        MATRIZ_TRANSICION[Estado.H.getId()][Alimento.n.getId()] = Estado.R.getId();

        // Lazos de persistencia: delta(Adulto, alimentoBase) -> Adulto
        MATRIZ_TRANSICION[Estado.S.getId()][Alimento.p.getId()] = Estado.S.getId();
        MATRIZ_TRANSICION[Estado.Z.getId()][Alimento.c.getId()] = Estado.Z.getId();
        MATRIZ_TRANSICION[Estado.O.getId()][Alimento.h.getId()] = Estado.O.getId();
        MATRIZ_TRANSICION[Estado.G.getId()][Alimento.i.getId()] = Estado.G.getId();
        MATRIZ_TRANSICION[Estado.R.getId()][Alimento.n.getId()] = Estado.R.getId();

        // Mutaciones: delta(Adulto, alimentoMutante) -> Super
        MATRIZ_TRANSICION[Estado.S.getId()][Alimento.py.getId()] = Estado.SS.getId();
        MATRIZ_TRANSICION[Estado.Z.getId()][Alimento.cy.getId()] = Estado.ZS.getId();
        MATRIZ_TRANSICION[Estado.O.getId()][Alimento.hx.getId()] = Estado.OS.getId();
        MATRIZ_TRANSICION[Estado.G.getId()][Alimento.ix.getId()] = Estado.GS.getId();
        MATRIZ_TRANSICION[Estado.R.getId()][Alimento.nx.getId()] = Estado.RS.getId();

        // Persistencia de Super Castas: delta(Super, alimentoMutante) -> Super
        MATRIZ_TRANSICION[Estado.SS.getId()][Alimento.py.getId()] = Estado.SS.getId();
        MATRIZ_TRANSICION[Estado.ZS.getId()][Alimento.cy.getId()] = Estado.ZS.getId();
        MATRIZ_TRANSICION[Estado.OS.getId()][Alimento.hx.getId()] = Estado.OS.getId();
        MATRIZ_TRANSICION[Estado.GS.getId()][Alimento.ix.getId()] = Estado.GS.getId();
        MATRIZ_TRANSICION[Estado.RS.getId()][Alimento.nx.getId()] = Estado.RS.getId();

        // Regresiones: delta(Super, alimentoBase) -> Adulto normal
        MATRIZ_TRANSICION[Estado.SS.getId()][Alimento.p.getId()] = Estado.S.getId();
        MATRIZ_TRANSICION[Estado.ZS.getId()][Alimento.c.getId()] = Estado.Z.getId();
        MATRIZ_TRANSICION[Estado.OS.getId()][Alimento.h.getId()] = Estado.O.getId();
        MATRIZ_TRANSICION[Estado.GS.getId()][Alimento.i.getId()] = Estado.G.getId();
        MATRIZ_TRANSICION[Estado.RS.getId()][Alimento.n.getId()] = Estado.R.getId();
    }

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

    public void alimentar(Alimento alimento) {
        if (this.estaMuerta()) {
            return;
        }

        int idProximoEstado = MATRIZ_TRANSICION[this.estadoActual.getId()][alimento.getId()];
        Estado estadoSiguiente = Estado.getPorId(idProximoEstado);

        if (estadoSiguiente == Estado.MUERTA) {
            historialTransiciones.add(" -(" + alimento.name() + ")-> " + Estado.MUERTA.getNombre());
            this.estadoActual = Estado.MUERTA;
        } else {
            historialTransiciones.add(" -(" + alimento.name() + ")-> " + estadoSiguiente.name());
            this.estadoActual = estadoSiguiente;
        }
    }

    public void imprimirReporte() {
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("HORMIGA N° %d:\n", id);
        System.out.print("  [TRANSICIONES]: ");
        System.out.println(String.join("", historialTransiciones));
        System.out.printf("  [ESTADO FINAL]: %s (%s)\n", estadoActual.name(), estadoActual.getNombre());
        
        boolean esAceptacion = estadoActual != Estado.L && estadoActual != Estado.H && estadoActual != Estado.MUERTA;
        System.out.printf("  [ESTADO DE ACEPTACIÓN]: %s\n", esAceptacion ? "SÍ (Madurez Alcanzada)" : "NO");
    }
}