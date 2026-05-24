package EvolucionHormigas;

public enum Alimento {
    p(0, "Proteína"),
    c(1, "Carnívoro"),
    h(2, "Herbívoro"),
    i(3, "Insectívoro"),
    n(4, "Nectarívoros"),
    py(5, "Gen y con proteína"),
    cy(6, "Gen y con Carnívoro"),
    hx(7, "Gen x con Herbívoro"),
    ix(8, "Gen x con Insectívoro"),
    nx(9, "Gen x con Nectarívoros");

    private final int id;
    private final String descripcion;

    Alimento(int id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }
}