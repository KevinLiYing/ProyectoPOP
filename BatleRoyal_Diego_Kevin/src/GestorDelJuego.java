import java.awt.*;
import java.util.*;
import java.util.List;

public class GestorDelJuego { //TODO: Revisa los nuevos codigos, para ver errores y mejorar cosas
    // Instancias
    Random random = new Random();
    private Scanner scanner = new Scanner(System.in);
    // Inicializar el jugador directamente
    private Personajes jugador;
    private int cantidadJugadores;
    private List <Personajes> listaJugadores = new ArrayList<>();
    // Lista para facilitar añadir caminos
    private List<String> caminos = new ArrayList<>(Arrays.asList("Armería", "Estación de Modificación", "Combate", "Campamento"));
    CombatePorTurnos combate = new CombatePorTurnos(this);
    // Lista de nombres en una sola línea
    AdministradorHerramientas gestorHerramienta;
    // Lista de nombres aleatorios
    private List<String> nombres = new ArrayList<>(List.of(
            "Alejandro", "Beatriz", "Carlos", "Diana", "Eduardo",
            "Fernanda", "Gabriel", "Héctor", "Isabel", "Javier",
            "Karina", "Luis", "Marta", "Nicolás", "Olga",
            "Pablo", "Quintín", "Raquel", "Sergio", "Teresa",
            "Úrsula", "Víctor", "Wendy", "Ximena", "Yolanda"
    ));
    public GestorDelJuego (AdministradorHerramientas gestorHerramientas ) {
        this.gestorHerramienta = gestorHerramientas;
        jugador = crearJugador();
        crearEnemigos();
        
    }
    public void seleccionarCaminos () {
        int opcionUsuario = 0;
        System.out.printf ("Por favor selecciona un camino aleatorio:\n");
        // Ocultar las opciones al usuario
        System.out.printf("0: ?    1: ?    2: ?    3: ?\n");
        barajarCaminos();
        do {
            try {
                opcionUsuario = scanner.nextInt();
            }
            catch (InputMismatchException e) {
                System.out.printf("Has introducido algún carácter que no es un numero. Vuelve a escoger el camino.\n");
            }
            // Comprobar que introduce un numero valido
            if (opcionUsuario < 0 && opcionUsuario >= 4) {
                System.out.printf ("Por favor selecciona un camino valido:\n");
            }
        } while (opcionUsuario < 0 && opcionUsuario >= 4);
        String caminoSeleccionado = caminos.get(opcionUsuario);
        // Revelamos los caminos al jugador
        for (int index = 0; index < caminos.size(); index++) {
            if (caminos.get(index).equals(caminoSeleccionado)) {
                // Resaltamos el camino seleccionado por el usuario en negritas
                System.out.printf("\033[0;1m%d. %s\033[0;0m\t", index, caminos.get(index));
            } else {
                // Imprimimos el resto de los caminos en el formato normal
                System.out.printf("%d. %s\t", index, caminos.get(index));
            }
        }
        // Nos aseguramos de que no haya una \n flotando en la memoria, para que así el siguiente input sea detectado de manera correcta
        System.out.printf("\n\n");
        switch (caminoSeleccionado) {
            case "Armenía":
                buscarArma();
                break;
            case "Estación de Modificación":
                buscarModificador();
                break;
            case "Combate":
                combate.empezarCombate();
                break;
            case "Campamento":
            	curar();
            	break;
        }
    }
    private void buscarArma() {
        // TODO
    }
    private void buscarModificador() {
        // TODO
    }
    private void barajarCaminos() {
        Collections.shuffle(caminos);
    }
    // Metodos de manejo de juego
    private void crearEnemigos() {
        int cantidadJugadores;
        cantidadJugadores = scanner.nextInt();
        Personajes enemigo;
        String nombreAleatorioEnemigo;
        System.out.printf ("generando enemigos:\n");
        setCantidadJugadores(cantidadJugadores);
        // Creación de los enemigos
        for (int i = 0; i < cantidadJugadores; i++) {
            nombreAleatorioEnemigo = nombres.get(random.nextInt(nombres.size()));
            enemigo = new Personajes(nombreAleatorioEnemigo);
            Roles rolEnemigo = enemigo.escogerRol(escogeRolAleatoria(), escogeHerramientaAleatoria());
            enemigo.rolPersonaje = rolEnemigo;
            listaJugadores.add(enemigo);
        }
    }
    private Personajes crearJugador () {
        Personajes jugador;
        String nombreRolSelecionado = "";
        String nombreJugador = "";
        boolean nombreValido = false;
        boolean rolValido = false;
        boolean herramientaValida = false;
        Herramientas heramientaJugador;
        System.out.printf ("Por favor dime el nombre de tu jugador  :\n");
        while (!nombreValido ) {
            nombreJugador = scanner.next();
            if (nombres != null) {
                nombreValido = true;
            }
            else {
                System.out.printf("Por favor introduce un nombre, este campo no puede estar vació\n");
            }
        }
        jugador = new Personajes(nombreJugador);
        System.out.printf("Por favor dime el rol de %s, (Asesino, Berserker, Guerrero, Barbaro):\n", nombreJugador);
        // Obligar al usuario a escoger uno de los roles disponibles
        while (!rolValido) {
            nombreRolSelecionado = scanner.next();
            if (nombreRolSelecionado.equals("Asesino") || nombreRolSelecionado.equals("Berserker") || nombreRolSelecionado.equals("Guerrero") || nombreRolSelecionado.equals("Barbaro")){
                rolValido = true;
            }
            else {
                System.out.printf("Rol no valido, por favor ingresa un rol valido\n");
            }
        }

        // Selección de herramienta del jugador
        System.out.printf("Por favor dime el arma que tendrás de la siguiente lista "
                + "(introduciendo el numero correspondiente al arma):\n");
        gestorHerramienta.mostrarHerramientas();
        int heramientaSeleccionada;
        int cantidadHerramientas = gestorHerramienta.getCantidadHarmas();
        while (!herramientaValida) {
        	
            heramientaSeleccionada = scanner.nextInt();
            if (heramientaSeleccionada >= cantidadHerramientas || heramientaSeleccionada <= cantidadHerramientas)
            {
                heramientaJugador = gestorHerramienta.getHerramienta(heramientaSeleccionada);
                Roles roleJugador = jugador.escogerRol(nombreRolSelecionado, heramientaJugador);
                jugador.rolPersonaje = roleJugador;
                herramientaValida = true;
            } else {
                System.out.printf("El numero no corresponde a ninguna aram, por favor, introduce un numero valido\n");
            }
        }
        System.out.printf("Cuantos enemigos quieres generar\n");
        listaJugadores.add(jugador);
        return jugador;
    }
    // Metodo para escoger un rol aleatorio
    private String escogeRolAleatoria ()
    {
        List<String> roles = new ArrayList<>(List.of("Asesino", "Berserker", "Guerrero", "Barbaro"));
        String randomRol = roles.get(random.nextInt(roles.size()));
        return randomRol;
    }
    // Metodo para escoger una herramienta aleatoria
    private Herramientas escogeHerramientaAleatoria () {
        int cantidadHerramientas = gestorHerramienta.getCantidadHarmas();
        int herramientaSeleccionada = random.nextInt(cantidadHerramientas);
        Herramientas herramientaEnemigo = gestorHerramienta.getHerramienta(herramientaSeleccionada);
        return herramientaEnemigo;
    }

    // Camino de campamento para curar al personaje
    public void curar() {
    	float vidaPersonaje = jugador.rolPersonaje.getVida();
    	float cantidadCurada = 25;
    	if((vidaPersonaje + cantidadCurada) >= 100) {
    		jugador.rolPersonaje.setVida(100);
    	}else {
    		jugador.rolPersonaje.setVida(vidaPersonaje + cantidadCurada);
    	}
    }
    
    // Geters
    public Personajes getJugador () {
        return jugador;
    }
    public List<Personajes> getListaJugadores () {
        return listaJugadores;
    }
    private void cierraArchivos() {
        scanner.close();
    }
    // Getter específico para gestión de la partida
    public int getCantidadJugadores() {
        return cantidadJugadores;
    }
    
    public void setCantidadJugadores(int CantidadJugadores) {
    	this.cantidadJugadores = CantidadJugadores;
    }
}
