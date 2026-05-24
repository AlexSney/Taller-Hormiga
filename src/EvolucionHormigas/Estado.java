package EvolucionHormigas;

public enum Estado {
    L(0, "Larva"),
    H(1, "Hormiga"),
    S(2, "Soldado"),
    Z(3, "Zángano"),
    O(4, "Obrera"),
    G(5, "Granjera"),
    R(6, "Reina"),
    SS(7, "Super Soldado"),
    ZS(8, "Super Zángano"),
    OS(9, "Super Obrera"),
    GS(10, "Super Granjera"),
    RS(11, "Super Reina"),
    MUERTA(12, "Muerta (Alimento Incorrecto)");

    private final int id;
    private final String nombre;

    Estado(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public static Estado getPorId(int id) {
        for (Estado e : values()) {
            if (e.getId() == id) {
                return e;
            }
        }
        return MUERTA;
    }
}