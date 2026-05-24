package EvolucionHormigas;

public enum Estado {
    L("Larva"),
    H("Hormiga"),
    S("Soldado"),
    Z("Zángano"),
    O("Obrera"),
    G("Granjera"),
    R("Reina"),
    SS("Super Soldado"),
    ZS("Super Zángano"),
    OS("Super Obrera"),
    GS("Super Granjera"),
    RS("Super Reina"),
    MUERTA("Muerta (Alimento Incorrecto)");

    private final String nombre;

    Estado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}