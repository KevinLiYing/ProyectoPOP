public class Berserker extends Roles{
    // Instancias
    private float porcentajeFuria;
    private boolean furiaActiva;
    private String habilidadUsada;
    // Cosntructor padre + constructor de Berserker
    public Berserker(Herramientas herramientaAsignada) {
        super(24f, 3, 100f, herramientaAsignada);
        porcentajeFuria = 0f;
        furiaActiva = false;
    }
    // Menu de habilidades
    @Override
    public void elegirHabilidad(int indeHabilidad, Personajes enemigos) {
        boolean habildadValida = false;
        while (!habildadValida) {
            switch (indeHabilidad) {
                case 1:
                    if (getEnergia() < 50) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return;
                    }
                    habilidadUsada = "Ataque débil";
                    ataqueDebil(enemigos);
                    gastarEnergia(50);
                    habildadValida = true;
                    break;
                case 2:
                    if (getEnergia() < 80) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return;
                    }
                    habilidadUsada = "Ataque devastador";
                    ataqueDevastador(enemigos);
                    gastarEnergia(80);
                    habildadValida = true;
                    break;
                case 3:
                    if (getEnergia() < 30) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return;
                    }
                    furia();
                    gastarEnergia(30);
                    habildadValida = true;
                    break;
                case 4:
                	habilidadUsada = "Habilidad especial";
                    habilidadEspecial(enemigos);
                    habildadValida = true;
                    break;
                case 5:
                	habilidadUsada = "descanso";
                    descansar(50);
                    habildadValida = true;
                    break;
                default:
                    throw new IllegalArgumentException("No hay tal habilidad: ");
            }
        }
    }
    @Override
    public void imprimirHabilidades() {
        System.out.printf("1. Ataque débil  2. Ataque devastador  3. furia  4. Habilidad especial   5. Descansar\n");
    }
    @Override
    public void pasiva() {
        float porcentajeVida = getVida() / getVIDA_MAXIMA();

        if (porcentajeVida <= 0.30f) {
            porcentajeFuria = 0.30f;
        } else if (porcentajeVida <= 0.40f) {
            porcentajeFuria = 0.20f;
        } else if (porcentajeVida <= 0.50f){
            porcentajeFuria = 0.50f;
        }
    }
    // Habilidades
    @Override
    public void ataqueDebil(Personajes enemigo)
    {
        var rolDelEnemigo = enemigo.rolPersonaje;
        float totalDamage = getDamage() + (((getDamage() * getDamageBonus()) + (getDamage() * porcentajeFuria)));
        rolDelEnemigo.perderVida(totalDamage);
        if (furiaActiva) {
            furiaActiva = false;
            porcentajeFuria -= 0.10f;
        }
    }

    public void ataqueDevastador(Personajes enemigo)
    {
        var rolDelEnemigo = enemigo.rolPersonaje;
        float totalDamage = getDamage() + (((getDamage() * getDamageBonus()) + (getDamage() * porcentajeFuria)));
        rolDelEnemigo.perderVida(totalDamage);
        if (furiaActiva) {
            furiaActiva = false;
            porcentajeFuria -= 0.10f;
        }
    }

    public void furia() {
        porcentajeFuria += 0.10f;
        furiaActiva = true;
    }

    @Override
    public void habilidadEspecial(Personajes enemigo) {
        // Se cura conforme al daño que haga (roboDeVida), o se le suma un 80% de furia o aumenta su furia permanentemente
        float roboDeVida = getDamage() + ((getDamage() * getDamageBonus()) + (getDamage() * porcentajeFuria));
        ataqueDebil(enemigo);
        setVida(getVida() + roboDeVida);
        if (getVida() > getVIDA_MAXIMA()) { setVida(getVIDA_MAXIMA()); }
    }

    @Override
    public void perderVida(float receivedDamage) {
        setVida(getVida() - receivedDamage);  // Si no esquiva recive daño, si esquiva no recive daño
        if (getVida() < 0) { setVida(0); } // Nos aseguramos de que la vida nunca sea menor que 0
    }
    @Override
    public String toString() {
        float totalDamageBonus = (getDamage() * getDamageBonus()) + (getDamage() * porcentajeFuria);
        final String EstadisticasBerserkers = "Clase berserker:\n" + "Vida: " + getVida() + " | Daño: " + getDamage()
                + " | Bonus total de daño: " + totalDamageBonus + " | Velocidad de ataque: " + getVelocidadDeAtaqueInicial() + " | Energía: "
                + getEnergia() + " | Porcentaje de furia: " + porcentajeFuria  + "\n";
        return EstadisticasBerserkers;
    }
	@Override
	public String getHabilidadUsada() {
		return habilidadUsada;
	}

}
