import java.util.Scanner;

public class EstructuraBuilder {

    private PaqueteDeComida PaqueteDeComida;
    private int MaximoCalorias;
    private boolean Alergias;

    private Scanner scanner = new Scanner(System.in);

    public EstructuraBuilder() {
        this.PaqueteDeComida = new PaqueteDeComida();
        this.MaximoCalorias = 0;
        this.Alergias = false;
    }

    public EstructuraBuilder setMaximoCalorias(int maxCalorias) {
        this.MaximoCalorias = maxCalorias;
        return this;
    }

    public EstructuraBuilder avoidAllergens(boolean evitar) {
        this.Alergias = evitar;
        return this;
    }

    public EstructuraBuilder SumarIngrediente(Ingredientes ingrediente) {

        if (ingrediente.isAlergias()) {

            System.out.println("\nEl ingrediente " + ingrediente.getNombre() + " es alergenico.");

            System.out.print("¿Eres alergico? (s/n): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();

            if (respuesta.equals("s")) {
                System.out.println("No se agrego " + ingrediente.getNombre() + " (usuario alrrgico).");
                return this;
            }
            else if (respuesta.equals("n")) {
                System.out.println("El usuario no es alergico al ingrediente.");
            }
            else {
                System.out.println("Respuesta invalida, No se agrega.");
                return this;
            }
        }

        if (PaqueteDeComida.getTotalCalorias() + ingrediente.getCalorias() > MaximoCalorias) {
            System.out.println("No se agrego " + ingrediente.getNombre() + " (supera el limite de calorias)");
            return this;
        }

        PaqueteDeComida.SumarIngrediente(ingrediente);
        System.out.println("\nAgregado: " + ingrediente.getNombre());
        return this;
    }

    public PaqueteDeComida Paquete() {
        return PaqueteDeComida;
    }

    public PaqueteDeComida getPaqueteDeComida() {
        return PaqueteDeComida;
    }
}