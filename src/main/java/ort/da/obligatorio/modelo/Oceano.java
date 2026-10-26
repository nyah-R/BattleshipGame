package ort.da.obligatorio.modelo;

public class Oceano {

    private int cantCeldasH;
    private int cantCeldasV;
    private Flota flota;
    // matriz celda
    // lista barcos

    public void validar() throws IngresoInvalidoException {
        if (this.cantCeldasH < 6 || this.cantCeldasH > 12 || this.cantCeldasV < 6 || this.cantCeldasV > 12) {
            throw new IngresoInvalidoException("Ingrese una cantidad comprendida entre 6 y 12 celdas ");
        }

    }

    /*
     * 3. Si el nombre del lugar de combate no es proporcionado, el sistema asignara
     * un texto aleatorio de 6 caracteres alfabéticos
     * en mayúsculas.
     * 3. Si el nombre del lugar de combate ya existe se muestra el mensaje “No se
     * puede librar más de una batalla en el mismo
     * lugar, cambie de nombre”.
     * 3. Si alguna cantidad de celdas del océano es menor a 6 o mayor a 12, se
     * indica un error específico.
     * 3. Si se ingresan más de 6 unidades de un tipo de embarcación, se indica un
     * error específico.
     * 3. Si todos los tipos de naves tienen 0 unidades, se indica un error
     * específico.
     * 3. Si el tamaño de la flota no entra en el océano, se indica un error
     * específico. Para eso, el sistema debe validar que la
     * densidad de ocupación de un océano sea menor al 25%, es decir, los barcos
     * colocados ocupan menos de la cuarta parte
     * de las celdas disponibles
     */

}
