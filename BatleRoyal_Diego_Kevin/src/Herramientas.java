public class Herramientas {
	// Instancias
	private String nombre;
	private float damage;
	// Constructor
	public Herramientas(String nombre, float damage) {
		setNombre(nombre);
		setDamage(damage);
	}
	// Muestra información
	@Override
	public String toString() {
		String infoHerramienta = "Nombre: " + getNombre() + "\n" + "Damage: " + getDamage();
		return infoHerramienta;
	}
	// Geters
	public String getNombre() {
		return nombre;
	}
	public float getDamage() {
		return damage;
	}
	// Seters
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setDamage(float damage) {
		this.damage = damage;
	}
}
