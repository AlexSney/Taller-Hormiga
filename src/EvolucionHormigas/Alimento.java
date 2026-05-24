package EvolucionHormigas;

public enum Alimento {
    p("Proteína"),
    c("Carnívoro"),
    h("Herbívoro"),
    i("Insectívoro"),
    n("Nectarívoros"),
    py("Gen y con proteína"),
    cy("Gen y con Carnívoro"),
    hx("Gen x con Herbívoro"),
    ix("Gen x con Insectívoro"),
    nx("Gen x con Nectarívoros");

    private final String descripcion;

    Alimento(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}