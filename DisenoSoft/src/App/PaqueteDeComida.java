import java.util.ArrayList;
import java.util.List;

public class PaqueteDeComida {

    private List<Ingredientes> ingrediente;
    private int totalCalorias;

    public PaqueteDeComida() {
        this.ingrediente = new ArrayList<>();
        this.totalCalorias = 0;
    }

    public void SumarIngrediente(Ingredientes ingredientee) {
        ingrediente.add(ingredientee);
        totalCalorias += ingredientee.getCalorias();
    }

    public int getTotalCalorias() {
        return totalCalorias;
    }

    public List<Ingredientes> getIngredients() {
        return ingrediente;
    }

    public void MostrarMenu() {
        System.out.println("===== Paquete De Comida Escolar =====");
        for (Ingredientes ing : ingrediente) {
            System.out.println("- " + ing.getNombre() + " (" + ing.getCalorias() + ") Calorias");
        }
        System.out.println("TOTAL: " + totalCalorias + " Calorias");
        System.out.println("=====================================");
    }
}
