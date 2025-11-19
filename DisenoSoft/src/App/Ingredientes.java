
public class Ingredientes {
    private String nombre;
    private int calorias;
    private boolean alergias;

    public Ingredientes(String nombre, int calorias, boolean alergias) {
        this.nombre = nombre;
        this.calorias = calorias;
        this.alergias = alergias;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCalorias() {
        return calorias;
    }

    public boolean isAlergias() {
        return alergias;
    }
}
