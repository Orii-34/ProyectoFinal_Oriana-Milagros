public class Pokemon{
    private String tipo;
    private int estadistica;
    private String nombre;
    private int nivel;
    private int nivAmistad;
    private int vida;
    private int fuerza;

    public String getTipo(){
        return tipo;
    }

    public int getEstadistica(){
        return estadistica;
    }

    public String getNombre(){
        return nombre;
    }

    public int getNivel(){
        return nivel;
    }

    public int getNivAmistad(){
        return nivAmistad;
    }

    public int getVida(){
        return vida;
    }

    public int getFuerza(){
        return fuerza;
    }

    public void setEstadistica(int estadistica){
        if (estadistica >= 5){
            this.estadistica = estadistica;
        }else {
            System.out.println("Error: La estadistica tiene que ser como minimo 5");
        }
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("Error: El nombre no puede estar vacío");
        }
    }

    public void setNivel(int nivel){
        if (nivel >= 1){
            this.nivel = nivel;
            this.mostrarEvolNivel();
        }else{
            System.out.println("Error: El nivel tiene que ser como minimo 1");
        }
    }

    public void setNivAmistad(int nivAmistad){
        if (nivAmistad >= 0){
            this.nivAmistad = nivAmistad;
        }else{
            System.out.println("Error: El nivel de amistad tiene que ser como minimo de 0");
        }
    }

    public void setVida(int vida){
        if (vida >= 3){
            this.vida = vida;
        }else{
            System.out.println("Error: La vida tiene que ser como minimo de 3");
        }
    }

    public void setFuerza(int fuerza){
        if (fuerza >= 10){
            this.fuerza = fuerza;
        }else{
            System.out.println("Error: La fuerza tiene que ser como minimo 10");
        }
    }

    public void setTipo(String tipo){
        if (tipo != null && !tipo.trim().isEmpty()) {
            this.tipo = tipo;
        } else {
            System.out.println("Error: El tipo no puede estar vacío");
        }
    }

    public void mostrarEvolNivel(){
        if (nivel >= 32){
            System.out.println("Tu pokémon a evolucionado");
        }else if (nivel >= 16){
            System.out.println("Tu pokémon a evolucionado");
        }else{

        }
    }

    public void mostrarEvolAmistad(){
        if (nivAmistad >= 220){
            System.out.println("Tu pokémon a evolucionado");
        }else{

        }
    }

    public Pokemon(String nombre, String tipo, int vida, int fuerza, int estadistica) {
        setEstadistica(estadistica);
        setFuerza(fuerza);
        setVida(vida);
        setTipo(tipo);
        setNombre(nombre);
    }
}