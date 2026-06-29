
import java.util.ArrayList;
import java.util.Scanner;

public class Pokemones{
    private ArrayList<Pokemon> ListaPokemones;

    public Pokemones(){
        ListaPokemones = new ArrayList<>();
    }

    public ArrayList<Pokemon> getListaPokemones() {
    return ListaPokemones;
    }

    public void mostrarLista() {
        System.out.println("--- LISTA DE POKÉMON ---");
        for (int i = 0; i < ListaPokemones.size(); i++) {
            System.out.println((i + 1) + ". " + ListaPokemones.get(i).getNombre());
        }
    }

    public void registrarPokemon(){
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Ingrese el nombre: ");
        String nombre = sc.nextLine();

        System.out.println("Ingrese tipo: ");
        String tipo = sc.nextLine();

        System.out.println("Vida inicial: ");
        int vida = sc.nextInt();

        System.out.println("Fuerza inicial: ");
        int fuerza = sc.nextInt();

        System.out.println("Estadistica inicial: ");
        int estadistica = sc.nextInt();
        sc.nextLine();

        Pokemon p1 = new Pokemon(nombre, tipo, vida, fuerza, estadistica);
        ListaPokemones.add(p1);
        System.out.println("¡" + nombre + " ha sido registrado!");
        
        sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error: ¡Debes ingresar números válidos para vida, fuerza y estadística!");
            sc.nextLine();
        }
    }
}
