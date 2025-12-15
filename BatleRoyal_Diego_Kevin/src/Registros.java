import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Registros {
	
	// Lineas máximas
    private final int maxLineas = 1000;  
	
    public Registros() {
    }
    
	// Pasarle array de herramientas y el contador de cuntas herramientas han sido creadas
	public void escribirHerramientasEnFichero(Herramientas[] herramientas, int contador) {
        try (FileWriter fichero = new FileWriter("HerramientasLog.txt");
             PrintWriter pwint = new PrintWriter(fichero)) {

            // Recorrer todas las herramientas y escribir sus detalles
            for (int i = 0; i < contador; i++) {
            	// Comprobar que se ha creado al menos una herramienta
                if (herramientas[i] != null) {
                    pwint.println("Nombre: " + herramientas[i].getNombre());
                    pwint.println("Daño: " + herramientas[i].getDamage());
                    pwint.println("-------------------------------------------");
                }
            }

            System.out.println("Se ha escrito la información de las herramientas en el archivo correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }
	
	// Método para escribir personajes en el archivo
	public void escribirPersonajesEnFichero(List<Personajes> list, Personajes jugador, int contador) {
	    try (FileWriter fichero = new FileWriter("PersonajesLog.txt");
	         PrintWriter pwint = new PrintWriter(fichero)) {

	        // Escribir los detalles del jugador
	        pwint.println("=======JUGADOR=========\n" + jugador.toString());
	        pwint.println("============ENEMIGOS===========");

	        // Recorrer todos los personajes y escribir sus detalles
	        for (int i = 0; i < list.size(); i++) { // Usar list.size() en lugar de contador
	            Personajes personaje = list.get(i); // Obtener el personaje en la posición i
	            if (personaje != null) {
	                pwint.println(personaje.toString()); // Escribir los detalles del personaje
	                pwint.println("-------------------------------------------");
	            }
	        }

	        System.out.println("Se ha escrito la información de los personajes en el archivo correctamente.");
	    } catch (IOException e) {
	        System.out.println("Error al escribir en el archivo: " + e.getMessage());
	    }
	}
    
	public void escribirRegistroCombate(Personajes jugadorActual, Personajes enemigoActual, int contadorTurnos) {
		// Borrar el archivo antes de escribir en él
        File archivo = new File("RegistroCombate.txt");
        if (archivo.exists()) {
            if (archivo.delete()) {
                //System.out.println("Archivo eliminado exitosamente.");
            } else {
                System.out.println("Error al eliminar el archivo.");
            }
        }
	    try (PrintWriter pwint = new PrintWriter(new FileWriter("RegistroCombate.txt", true))) {
	        pwint.printf("Inicia el combate entre %s y %s%n----------------------------------------------------%n",
	                     jugadorActual.getNombrePersonaje(), enemigoActual.getNombrePersonaje());

	        for (int i = 1; i <= contadorTurnos; i++) {
	        	float vidaJugadorActual = jugadorActual.rolPersonaje.getVida();
	        	float vidaEnemigoActual = enemigoActual.rolPersonaje.getVida();
	            if (i % 2 != 0) { // Turno del jugador
	                pwint.printf("Turno %d - Jugador: %s%nVida: %.2f%nHabilidad usada: %s%nDaño infligido: %.2f%n----------------------------------------------------%n",
	                             i, jugadorActual.getNombrePersonaje(), vidaJugadorActual,jugadorActual.rolPersonaje.getHabilidadUsada(), jugadorActual.rolPersonaje.getDamage());
	            } else { // Turno del enemigo
	                pwint.printf("Turno %d - Enemigo: %s%nVida: %.2f%nHabilidad usada: %s%nDaño infligido: %.2f%n----------------------------------------------------%n",
	                             i, enemigoActual.getNombrePersonaje(), vidaEnemigoActual, enemigoActual.rolPersonaje.getHabilidadUsada(), enemigoActual.rolPersonaje.getDamage());
	            }
	        }

	        // Resultado final
	        String ganador = jugadorActual.rolPersonaje.getVida() > 0 ? jugadorActual.getNombrePersonaje() : enemigoActual.getNombrePersonaje();
	        pwint.printf("¡El ganador del combate es %s!%n", ganador);
	        System.out.println("Registro de combate escrito correctamente.");
	    } catch (IOException e) {
	        System.out.println("Error al escribir el archivo: " + e.getMessage());
	    }
	    
	    limitarArchivo();
	}
	private void limitarArchivo() {
		try {
            // Leer todas las líneas del archivo y almacenarlas en una lista
            List<String> lineas = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader("RegistroCombate.txt"))) {
                String linea;
                while ((linea = reader.readLine()) != null) {
                    lineas.add(linea);
                }
            }

            // Si el archivo tiene más de 1000 lineas eliminar las más antiguas
            if (lineas.size() > maxLineas) {
                lineas = lineas.subList(lineas.size() - maxLineas, lineas.size()); // Solo mantener las últimas 100 líneas
            }

            // Sobrescribir el archivo con las últimas 1000 líneas
            try (PrintWriter writer = new PrintWriter(new FileWriter("RegistroCombate.txt"))) {
                for (String linea : lineas) {
                    writer.println(linea);
                }
            }

        } catch (IOException e) {
            System.out.println("Error al limitar el archivo a las últimas " + maxLineas + " líneas: " + e.getMessage());
        }
    }
    



	
}
