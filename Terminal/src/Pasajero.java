public class Pasajero {
    private String nombre;
    private String origen;
    private String destino;
    private int indiceDestino;   // posición del destino en la ruta
    private double precio;
    private int asiento;         // número de asiento (1 a 20)

    public Pasajero(String nombre, String origen, String destino,
                    int indiceDestino, double precio, int asiento) {
        this.nombre = nombre;
        this.origen = origen;
        this.destino = destino;
        this.indiceDestino = indiceDestino;
        this.precio = precio;
        this.asiento = asiento;
    }

    public String getNombre() { return nombre; }
    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }
    public int getIndiceDestino() { return indiceDestino; }
    public double getPrecio() { return precio; }
    public int getAsiento() { return asiento; }
}