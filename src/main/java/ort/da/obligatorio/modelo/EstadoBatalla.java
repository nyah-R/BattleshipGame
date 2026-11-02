package ort.da.obligatorio.modelo;

public abstract class EstadoBatalla {

    private Batalla batalla;
    private String nombre;

    public EstadoBatalla(Batalla batalla, String nombre) {
        this.batalla = batalla;
        this.nombre = nombre;
    }

    public Batalla getBatalla() {
        return batalla;
    }

    public String getNombre() {
        return nombre;
    }

    // poner los metodos abstractos que implementa la batalla

}
