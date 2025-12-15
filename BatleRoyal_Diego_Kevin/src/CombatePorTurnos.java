import java.util.Random;
import java.util.Scanner;

public class CombatePorTurnos {
    private Random rand = new Random();
    private Scanner input = new Scanner(System.in);
    private GestorDelJuego adminitradorDeJuego;
    private int contadorTurnos;
    private Personajes enemigoActivo;
    private int enemigosRestantes;
    
    public CombatePorTurnos (GestorDelJuego adminitradorDeJuego) {
        this.adminitradorDeJuego = adminitradorDeJuego;
        contadorTurnos = 1;
    	enemigoActivo = null;
    }
    public void empezarCombate () {
    	
        // Decidir quien empieza primero aleatoriamente
        String turnoDe = (rand.nextInt(2) == 0) ? "Jugador" : "Enemigo";
        int indexAleatorio = rand.nextInt(adminitradorDeJuego.getListaJugadores().size());
        // Escoger un enemigo aleatorio de la lista
        var enemigoActual = adminitradorDeJuego.getListaJugadores().get(indexAleatorio);
        var jugadorActual = adminitradorDeJuego.getJugador();
        
        float vidaEnemigoActual = enemigoActual.rolPersonaje.getVida();
        float vidaJugadorActual = jugadorActual.rolPersonaje.getVida();
        
        System.out. printf("Te has encontrado un Enemigo");
        enemigoActivo = enemigoActual;
        enemigosRestantes = adminitradorDeJuego.getCantidadJugadores();
        boolean inicioCombate = true;
        
        while (vidaJugadorActual > 0 && vidaEnemigoActual > 0) {
            if (turnoDe == "Jugador") {
                turnoJugador(jugadorActual, enemigoActual, inicioCombate);
                calcularReptirTurno(jugadorActual, turnoDe);
            } else {
                turnoEnemigo(enemigoActual, jugadorActual, inicioCombate);
                calcularReptirTurno(enemigoActual, turnoDe);
            }
            if (inicioCombate) {
                inicioCombate = false;
            }
            // Actualizar los valores de vida
            vidaJugadorActual = jugadorActual.rolPersonaje.getVida();
            vidaEnemigoActual = enemigoActual.rolPersonaje.getVida();
            contadorTurnos++;
        }

        // Si pierde el enemigo quitarlo de la lista para que no pueda repetirse
        if(vidaEnemigoActual <= 0) {
        	enemigosRestantes--;
        	adminitradorDeJuego.setCantidadJugadores(enemigosRestantes);
        	adminitradorDeJuego.getListaJugadores().remove(indexAleatorio);
        	System.out.println("Has ganado esta batalla");
        	
        	// Reasignar enemigoActivo solo si quedan enemigos
            if (!adminitradorDeJuego.getListaJugadores().isEmpty()) {
                int nuevoIndexAleatorio = rand.nextInt(adminitradorDeJuego.getListaJugadores().size());
                enemigoActivo = adminitradorDeJuego.getListaJugadores().get(nuevoIndexAleatorio);
            } else {
                enemigoActivo = null; // Ya no hay enemigos
            }
        	
        }
    }
    // Metodo para ayudar al jugador escoger su opción
    private void turnoJugador (Personajes jugadorActual, Personajes enemigoActual, boolean inicioCombate) {
        var enemigo = enemigoActual.rolPersonaje;
        var jugador = jugadorActual.rolPersonaje;
        var nombreEnemigo = enemigoActual.getNombrePersonaje();
        var nombreJugador = jugadorActual.getNombrePersonaje();
        int habilidadSeleccionada;
        
        if (inicioCombate) {
            System.out.printf("El jugador %s comienza el combate\n", nombreJugador);
            System.out.println(jugador.toString());
            System.out.printf("Contra el contrincante %s\n", nombreEnemigo);
            System.out.println(enemigo.toString());
        }
        else {
            System.out.printf("Es tu turno %s\n", nombreJugador);
            System.out.println(jugador.toString());
        }
        jugador.imprimirHabilidades();
        habilidadSeleccionada = input.nextInt();
        jugador.elegirHabilidad(habilidadSeleccionada, enemigoActual);
    }

    // Método para la acción del enemigo
    private void turnoEnemigo (Personajes enemigoActual, Personajes jugadorActual, boolean inicioCombate) {
        var enemigo = enemigoActual.rolPersonaje;
        var jugador = jugadorActual.rolPersonaje;
        var nombreEnemigo = enemigoActual.getNombrePersonaje();
        var nombreJugador = jugadorActual.getNombrePersonaje();
        int habilidadSeleccionada;
        if (inicioCombate) {
            System.out.printf("El jugador contrincante %s comienza el combate\n", nombreEnemigo);
            System.out.println(enemigo.toString());
            System.out.printf("Contra el jugador %s\n", nombreJugador);
            System.out.println(jugador.toString());
        }
        else {
            System.out.printf("Es el turno del contrincante %s\n", nombreEnemigo);
            System.out.println(enemigo.toString());
        }
        enemigo.imprimirHabilidades();
        habilidadSeleccionada = rand.nextInt(5) + 1; // 1 a 5
        enemigo.elegirHabilidad(habilidadSeleccionada, enemigoActual);
    }
    
    private boolean calcularReptirTurno (Personajes atacante, String turnoDe) {
    var jugadorActual = adminitradorDeJuego.getJugador();
    String nombreJugador = jugadorActual.getNombrePersonaje();
    String nombreAtacante = atacante.getNombrePersonaje();
    atacante.rolPersonaje.calcularProbabilidadRepetirTurno();
    float probabilidadTurnoExtra = atacante.rolPersonaje.getProbabilidadRepetirTurno();
    float probabilidadDeRepeticion = rand.nextFloat(100);
    if (probabilidadDeRepeticion < probabilidadTurnoExtra) {
        return true;
    }
    if (nombreJugador == nombreAtacante) {
        turnoDe = "Enemigo";
    }
    else
    {
        turnoDe = "Jugador";
    }
    return false;
    }

    
    public int getContadorTurnos() {
    	return contadorTurnos;
    }
    
    public Personajes getEnemigoActivo() {
    	return enemigoActivo;
    }
    
    public int getEnemigosRestantes() {
    	return enemigosRestantes;
    }

}
