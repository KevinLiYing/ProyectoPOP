import java.util.Random;
import java.util.Scanner;

public class AdministradorHerramientas implements IModificable{
	//Instancias
	Scanner entrada = new Scanner(System.in);
	Random rand = new Random();
	// ALmacenamos las herramientas en un array
	private Herramientas[] herramientas;
	// Cuantas herramientas hay en el array
	private int contadorHerramientas;

	// Valores numéricos para las herramientas
	private float randomDamage;
	private final float MAX_DAMAGE = 10;
	private int capcidad = 5;
	// Variables para entrada de usuario
	private String nombreHerramienta = "";
	private float damage = 0;
	// Comprobación para datos introducidos
	private Boolean nombreValido;
	private Boolean validDamage;
	// Arrays para generar nombre aleatorio
	private static final String[] nombresCompuestos = {
			// Para generar nombres aleatorios
			"Titan", "Razor", "Blaze", "Storm", "Iron", "Thunder", "Inferno", "Steel", "Viper", "Chaos",

			"Axe", "Sword", "Hammer", "Blade", "Fist", "Spear", "Bow", "Shuriken", "Claw", "Mace"
	};
	// Al constructor le pasamos la capacidad de las armas
	public AdministradorHerramientas(int capacidad) {
		herramientas = new Herramientas[capacidad];
		contadorHerramientas = 0;
	}
	// Si el jugador quiere agregar una herramienta
    public void agregarHerramienta() {
    	if (contadorHerramientas > herramientas.length) {
			System.out.printf("Ya no se pueden agregar más herramientas, has llegado al limite.\n");
			return;
		}
		else if (contadorHerramientas == 0) {
			System.out.println("Introduzca una de las siguientes opciones\n0. Generar herramientas\t\t1. Crear herramientas");
		}
		else {
			System.out.printf("Si quieres generar las herramientas que faltan pulsa 0\t\tSi quieres seguir creando herramientas pulsa 1.\n");
		}
	    // Esperamos que el usuario introduzca un entero
    	int opcionUsuario = entrada.nextInt();
    	switch (opcionUsuario) {
			case 0:
			{
				generarHerramientas();
				break;
			}
			case 1:
			{
				crearHerramientas();
				agregarHerramienta(); // Le preguntamos al usuario si quiere generar las heramietas que faltan o crearlas el mismo
				break;
			}
		}
    }
    // Método para que el usuario introdusca las hermaientas manualmente
	public void crearHerramientas() {
		if (contadorHerramientas >= herramientas.length) {
			// Salir en caso de que no haya más espacio
			System.out.println("No se pueden agregar más herramientas. El límite ha sido alcanzado.");
			return;
		}
		// Comprobación de introduccion de datos
		while (!nombreValido) {
			try { // TODO: Maybe make it a method introducirDatosHerramienta and in that case change the name of this method
				System.out.println("Ingresa el nombre de la herramienta:");
				nombreHerramienta = entrada.nextLine().trim();  // Leer el nombre de la herramienta y eliminar espacios al principio y al final
			} catch (IllegalArgumentException e) {
				System.out.println("\nIntroduzca un nombre valido\n");
			}
			if (nombreHerramienta.isEmpty()) {
				System.out.printf("El nombre no puede estar vacío.\n");
			}
			else {
				nombreValido = true; // Si no hay excepción, el nombre es válido
			}
		}

		while (!validDamage) {
			try {
				// Queremos limitar el daño del arma
				System.out.println("Ingresa el daño de la herramienta (número positivo, máx daño " + MAX_DAMAGE + "):");
				damage = entrada.nextInt();
			} catch (IllegalArgumentException e) {
				System.out.println("Introduzca un numero entero\n");
			}
			// Por si acaso para numeros negativos
			if (damage <= 0) {
				System.out.printf("El daño debe ser mayor que 0.\n");
			} else if(damage > MAX_DAMAGE) {
				damage = MAX_DAMAGE;
				System.out.printf("El daño supera el máximo admitido, por lo defecto se le asigna el máximo permitido: " + MAX_DAMAGE + "\n");
				validDamage = true;
			} else {
				validDamage = true;
			}
		}
		// Almacenamos la herramienta
		herramientas[contadorHerramientas] = new Herramientas(nombreHerramienta,damage);
		contadorHerramientas++;
		var herramientasRestantes = herramientas.length - contadorHerramientas;
		System.out.println("Se ha agregado la siguiente herramienta: " + nombreHerramienta + " , con daño " + damage);
		System.out.println("Puedes introducir: " + herramientasRestantes + " herramientas más");
	}
    // Metodo para rellenar los datos del resto de herramientas
    public void generarHerramientas() {
    	// Nombre aleatorio
    	if (contadorHerramientas >= herramientas.length) {
			System.out.println("No se pueden agregar más herramientas. El límite ha sido alcanzado.");
			return;
		}
		randomDamage = rand.nextInt((int) MAX_DAMAGE) + 1; // Daño entre 1 y 10
		herramientas[contadorHerramientas] = new Herramientas(generarNombre(), randomDamage);
		contadorHerramientas++;
    }
    
    // Mostrará la informacion de todas las herramientas
	public void mostrarHerramientas() {
		System.out.println("\nInformación de todas las herramientas:");
		for (int herramientaActual = 0; herramientaActual < contadorHerramientas; herramientaActual++) {
			System.out.println(herramientas[herramientaActual].toString());
		}
	}
	
	// Método para obtener un nombre de herramienta aleatorio concatenado
    public String generarNombre() {
		int indexAleatorio = rand.nextInt(10); // Index 0 to 9
		String primeraParte = nombresCompuestos[indexAleatorio];
		indexAleatorio = rand.nextInt(10) + 10; // Index 10 to 19
		String segundaParte = nombresCompuestos[indexAleatorio];
		// Generamos nombre compuesto, juntando hambas partes
		String nombreGenerado = primeraParte + " " + segundaParte;
		return nombreGenerado;
    }
    
    

    @Override
	public void modificar() {
		System.out.println("Introduzca una de las siguientes opciones\n0. No modificar herramienta\t\t1. Modificar herramienta");
		int respuesta = entrada.nextInt();
		if(respuesta == 0) { // Si es 1 modificará una herramienta
			System.out.println("\nNo se va a modificar la herramienta");
			return;
		}
		// Mostrar las herramientas para que usuario pueda elegir
		mostrarHerramientas();
		System.out.println("Introduzca una de la herramienta que quiera modificar: ");
		int herramientaAModificar = entrada.nextInt();
		comprobarModificacion(herramientaAModificar);
		var herramientaModificada = herramientas[herramientaAModificar];
		System.out.println("\nSe ha modificado la herramienta: " + herramientaModificada.getNombre() + " , con daño " + herramientaModificada.getDamage());
	}
    
	@Override
	public void comprobarModificacion(int herramientaAModificar) {
	    System.out.println("Modificar la herramienta");
	    String nuevoNombre = "";
	    nombreValido = false;
		validDamage = false;
		// Comprobación de introduccion de datos
		while (!nombreValido) {
            try {
                System.out.println("Ingresa el nuevo nombre de la herramienta:");
                nuevoNombre = entrada.nextLine().trim();  // Leer el nombre de la herramienta y eliminar espacios al principio y al final
            } catch (IllegalArgumentException e) {
            	System.out.println("\nIntroduzca un nombre valido\n");
            }
			if (nuevoNombre.isEmpty()) {
				throw new IllegalArgumentException("El nombre no puede estar vacío.");
			}
			else { nombreValido = true; } // Si no hay excepción, el nombre es válido
        }
	    // Inicializar el valor
	    float updatedDamage = -1;
	    var updatedMaxDamage = MAX_DAMAGE + capcidad;
	    while (!validDamage) {
            try {
                System.out.println("Ingresa el nuevo daño de la herramienta (número positivo, máx daño" + updatedMaxDamage + " ):");
				updatedDamage = entrada.nextInt();
				capcidad += 5;
	
            } catch (IllegalArgumentException e) {
                System.out.println("\nIntroduzca un numero entero\n");
            }
			if (updatedDamage <= 0) {
				System.out.println("El daño debe ser mayor que 0.");
			} else if(updatedDamage > updatedMaxDamage) {
				updatedDamage = updatedMaxDamage; // Limitar el daño de las armás
				System.out.printf("El daño supera el máximo admitido, por lo defecto se le asigna el máximo permitido: " + MAX_DAMAGE + "\n");
				validDamage = true;
			}
        }
	    // Asignamos el nuevo nombre y daño
	    herramientas[herramientaAModificar].setNombre(nuevoNombre);
	    herramientas[herramientaAModificar].setDamage(updatedDamage);
	}
	// Seters
	public void setHerramientas(Herramientas[] herramientas) {
		this.herramientas = herramientas;
	}
	// Getres
	public Herramientas[] getListaHerramientas() {
		return herramientas;
	}
	public Herramientas getHerramienta(int herraminentaSelecionada) {
		return herramientas[herraminentaSelecionada];
	}
	public int getCantidadHarmas() {
    	return contadorHerramientas;
    }
}
