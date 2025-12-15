public interface IComportamientoRol // TODO: void informacionHabilidades
{
    // Método para elegir una habilidad
    void elegirHabilidad(int indexHabilidad, Personajes enemigo);
    // Método para imprimir todas las habilidades a escoger
    void imprimirHabilidades();
    // Método para definir la habilidad pasiva
    void pasiva();
    // Método para realizar ataques devil
    void ataqueDebil(Personajes enemigo);
    // Método para realizar la habilidad especial
    void habilidadEspecial(Personajes enemigo);
    void perderVida (float resiveDamage);
    // Método para obtener información de la clase
    @Override
    String toString();
	String getHabilidadUsada();

}
