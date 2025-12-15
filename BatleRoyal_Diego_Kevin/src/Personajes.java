public class Personajes
{
	
    private String nombrePersonaje;
    private String clase;
     Roles rolPersonaje;

    Personajes(String nombrePersonaje) {
        this.nombrePersonaje = nombrePersonaje;
    }

    public Roles escogerRol (String nombreClase, Herramientas herramientaAsignada) {
        switch (nombreClase) {
            case "Guerrero":
            	clase = "Guerrero";
                return rolPersonaje = new Guerrero(herramientaAsignada);
            case "Asesino":
            	clase = "Asesino";
                return rolPersonaje = new Asesino(herramientaAsignada);
            case "Berserker":
            	clase = "Berserker";
                return rolPersonaje = new Berserker(herramientaAsignada);
            case "Barbaro":
            	clase = "Barbaro";
                return rolPersonaje = new Barbaro(herramientaAsignada);
            default:
                throw new IllegalArgumentException("Clase no válida: " + nombreClase);
        }
    }
    // Geters
    public String getNombrePersonaje()
    {return nombrePersonaje;}

    public String toString() {
    	return String.format("Nombre: %s \n Clase: %s \n Vida: %.2f \n Defensa: %.2f \n Energía: %.2f \n Daño: %.2f \n Velocidad de ataque: %d"
    			,getNombrePersonaje(), getClase() ,rolPersonaje.getVida(), rolPersonaje.getDefensa(), rolPersonaje.getEnergia(), rolPersonaje.getDamage(), rolPersonaje.getVelocidadDeAtaque());
    }
    public String getClase() {
    	return clase;
    }
}
