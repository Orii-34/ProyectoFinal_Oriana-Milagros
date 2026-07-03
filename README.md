En este informe vamos a ver como funcionan y conectan todas las clases entre sí.
Las clases se conectan mediante la clase Pokemon donde se crean los diferentes pokemones que van a utilizar las demás clases.
La clase Pokémon define los atributos (nombre, vida, nivel, etc) y acciones de cada criatura usando encapsulamiento (private) y setters con validaciones para asegurar que los datos agregados no sean negativos.
La segunda clase, Pokemones, funciona como una lista que utiliza un ArrayList para guardar muchos objetos, en este caso pokemones, y permitirte listarlos o buscarlos por su posición.
La tercera clase, Batalla, recibe dos objetos, compara sus fuerzas y modifica sus estados, como subir el nivel del ganador.
Y la última, la clase del Main utiliza un menú interactivo con switch y un bucle do-while para que puedas elegir acciones sin que el programa se cierre a menos de que se elija esa opción.
Para que este programa funcione sin ningún fallo utilizanos un Try-catch que garantiza que el programa sea robusto y, que, si el usuario ingresa una letra cuando se espera un número, el sistema captura el error y evita que el programa "explote".
