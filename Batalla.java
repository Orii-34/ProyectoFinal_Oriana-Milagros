public class Batalla{
    public void iniciarBatalla(Pokemon p1, Pokemon p2){
        
        int vidaRest;
        int masEstadis;
        int fuerGanada;
        int nivSubido;

        if (p1.getFuerza() > p2.getFuerza()){
            vidaRest = p2.getVida()- 2;
            masEstadis = p1.getEstadistica() + 5;
            fuerGanada = p1.getFuerza() + 3;
            nivSubido = p1.getNivel() + 1;

            System.out.println("¡"+p1.getNombre()+" ha ganado!");
            System.out.println("Ha "+p2.getNombre()+" le quedan "+vidaRest+ " puntos de vida");
            System.out.println(""+p1.getNombre()+" ha ganado 5 puntos de estadistica, 3 de fuerza y 1 de nivel");
            System.out.println("Estadistica: "+masEstadis+", Fuerza: "+fuerGanada+", Nivel: "+nivSubido);

            p1.setEstadistica(masEstadis);
            p1.setFuerza(fuerGanada);
            p1.setNivel(nivSubido);
            p2.setVida(vidaRest);

        }else if (p2.getFuerza() > p1.getFuerza()){
            vidaRest = p1.getVida() - 2;
            masEstadis = p2.getEstadistica() + 5;
            fuerGanada = p2.getFuerza() + 3;
            nivSubido = p2.getNivel() + 1;

            System.out.println("¡"+p2.getNombre()+" ha ganado!");
            System.out.println("Ha "+p1.getNombre()+" le quedan "+vidaRest+ " puntos de vida");
            System.out.println(""+p2.getNombre()+" ha ganado 5 puntos de estadistica, 3 de fuerza y 1 de nivel");
            System.out.println("Estadistica: "+masEstadis+", Fuerza: "+fuerGanada+", Nivel: "+nivSubido);

            p2.setEstadistica(masEstadis);
            p2.setFuerza(fuerGanada);
            p2.setNivel(nivSubido);
            p1.setVida(vidaRest);
            
        } else{
            System.out.println("¡Empate!");
        }
    }
}