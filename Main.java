import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pokemones pk = new Pokemones();
        Batalla bt = new Batalla();
        int opcion;

        do{
            System.out.println("\n--- MENÚ POKÉMON ---");
            System.out.println("1.Registrar Pokémon");
            System.out.println("2.Ver lista");
            System.out.println("3.Batalla");
            System.out.println("4.Evolucionar Pokémon");
            System.out.println("5.Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion){
                case 1:
                    pk.registrarPokemon();
                    break;
                case 2:
                    pk.mostrarLista();
                    break;
                case 3:
                    pk.mostrarLista();
                    System.out.print("Elija el número del primer Pokémon: ");
                    int posi1 = sc.nextInt() - 1;
                    System.out.print("Elija el número del segundo Pokémon: ");
                    int posi2 = sc.nextInt() - 1;
                    sc.nextLine();

                    Pokemon p1 = pk.getListaPokemones().get(posi1);
                    Pokemon p2 = pk.getListaPokemones().get(posi2);

                    System.out.println("Iniciando modo batalla...");
                    bt.iniciarBatalla(p1, p2);
                    break;
                case 4:
                    pk.mostrarLista();
                    System.out.print("Selecciona el número del Pokémon a evolucionar: ");
                    int posi = sc.nextInt() - 1;
                    sc.nextLine();

                    Pokemon pEvol = pk.getListaPokemones().get(posi);
                    pEvol.mostrarEvolNivel();
                    pEvol.mostrarEvolAmistad();
                    break;
                case 5:
                    System.out.println("¡Saliendo del juego!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
                
        }while (opcion != 5);
        sc.close();
    }
    
}