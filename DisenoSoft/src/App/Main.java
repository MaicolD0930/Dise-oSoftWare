import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

            // Ingredientes disponibles
        List<Ingredientes> catalogo = new ArrayList<>();
        catalogo.add(new Ingredientes("Arroz", 150, false));
        catalogo.add(new Ingredientes("Pescao", 100, false));
        catalogo.add(new Ingredientes("Nueces", 50, true));
        catalogo.add(new Ingredientes("Manzana", 40, false));
        catalogo.add(new Ingredientes("Frijoles", 150, false));
        catalogo.add(new Ingredientes("Queso", 100, true));
        catalogo.add(new Ingredientes("Leche", 60, true));
        catalogo.add(new Ingredientes("Agua-Panela", 40, false));
        catalogo.add(new Ingredientes("Agua", 10, false));
        catalogo.add(new Ingredientes("Coca-Cola", 300, false));

        System.out.println("""
            ==================================
             SISTEMA DE PAQUETES ALIMENTICIOS
            ==================================
            """);

        System.out.print("Ingrese el límite de calorías del combo de comida: ");
        int limite = scanner.nextInt();

        EstructuraBuilder paqueteC = new EstructuraBuilder()
                .setMaximoCalorias(limite);

        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- INGREDIENTES DISPONIBLES ---");
            for (int i = 0; i < catalogo.size(); i++) {
                Ingredientes ing = catalogo.get(i);
                System.out.println((i + 1) + ". " + ing.getNombre() + " - " + ing.getCalorias() + " Calorias"
                        + (ing.isAlergias() ? " (ALERGENO)" : ""));
            }
            System.out.println("0. Finalizar catalogo");
            System.out.println("-------------------------------");

            System.out.print("Seleccione un ingrediente: ");
            int opcion = scanner.nextInt();

            if (opcion == 0) {
                continuar = false;
                break;
            }

            if (opcion < 1 || opcion > catalogo.size()) {
                System.out.println("Opción inválida.");
                continue;
            }

            Ingredientes seleccionado = catalogo.get(opcion - 1);
            paqueteC.SumarIngrediente(seleccionado);

            System.out.println("Calorías actuales: " + paqueteC.getPaqueteDeComida().getTotalCalorias());
            System.out.println("Límite permitido: " + limite + " Calorias");

            if (paqueteC.getPaqueteDeComida().getTotalCalorias() == limite) {
                System.out.println("Límite exacto alcanzado. Finalizando...");
                continuar = false;
            }
        }

        PaqueteDeComida paqueteFinal = paqueteC.Paquete();

        System.out.println("\nCombo de Comida:");
        paqueteFinal.MostrarMenu();

        scanner.close();
    }
}