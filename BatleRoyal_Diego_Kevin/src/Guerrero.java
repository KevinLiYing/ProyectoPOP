public class Guerrero extends Roles // TODO: Add comments to the code
{
    // Instancias
    private float escudo;
    private boolean escudoActivado;
    private boolean hablidadEspecialActiva; // TODO: Might need to make it a variable of BaseClases, we will se while we develop the rest of the clases
    private String habilidadUsada;
    // Cosntructor padre + constructor de Guerrero
    public Guerrero(Herramientas herramientaAsignada) {
        super(12, 5, 100, herramientaAsignada);
        escudo = 0;
        escudoActivado = false;
        hablidadEspecialActiva = false;
    }
    // Menu de habilidades
    @Override
    public void elegirHabilidad(int indexHabilidad, Personajes enemigo) {
        boolean habildadValida = false;
        while (!habildadValida) {
            switch (indexHabilidad) {
                case 1:
                    if (getEnergia() < 30) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return; // Salir para permitir elegir otra habilidad
                    }
                    habilidadUsada = "Ataque débil";
                    gastarEnergia(30);
                    ataqueDebil(enemigo);
                    habildadValida = true;
                    break;
                case 2:
                    if (getEnergia() >= 50) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return; // Salir para permitir elegir otra habilidad
                    }
                    habilidadUsada = "Ataque fuerte";
                    gastarEnergia(50);
                    ataqueFuerte(enemigo);
                    habildadValida = true;
                    break;
                case 3:
                    if (getEnergia() < 10) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return; // Salir para permitir elegir otra habilidad
                    }
                    habilidadUsada = "Bloqueo";
                    gastarEnergia(10);
                    bloqueo();
                    habildadValida = true;
                    break;
                case 4: // TODO:  Cada cierto daño infligido a un enemigo + daño resivido o cada ciertos turnos
                	habilidadUsada = "Habilidad especial";
                    gastarEnergia(80);
                    habilidadEspecial(enemigo);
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
        System.out.printf("1. Ataque débil  2. Ataque fuerte  3. bloqueo  4. Habilidad especial   5. Descansar\n");
    }
    @Override
    public void pasiva() {
        float porcentajeVida = getVida()/getVIDA_MAXIMA();
        if (porcentajeVida <= 0.50f) {  // Adquiere 10% de defensa si la vida es igual o menor quel 50%
            setDefensa(0.10f);
        }else {
            setDefensa(0.0f);
        }
    }
    // Habilidades
    @Override
    public void ataqueDebil(Personajes enemigo) {
        var rolDelEnemigo = enemigo.rolPersonaje;
        rolDelEnemigo.perderVida(getDamage());
    }

    public void ataqueFuerte(Personajes enemigo) {
        var rolDelEnemigo = enemigo.rolPersonaje;
        float totalDamage = getDamage() + (getDamage() * getDamageBonus());
        rolDelEnemigo.perderVida(totalDamage);
    }

    private void bloqueo() {
        escudoActivado = true;
        escudo = 10;
    }

    @Override
    public void habilidadEspecial(Personajes enemigo) {
        setDamageBonus(0.50f);
        escudo = 20;
        escudoActivado = true;
        ataqueFuerte(enemigo);
        setDamageBonus(0.10f);
    }

    @Override
    public void perderVida(float receivedDamage) {
        float totalDamage = receivedDamage - (receivedDamage * getDefensa());
        if (escudoActivado) {
            desgastarEscudo(totalDamage);
        }else {
            setVida(getVida() - totalDamage);  // Si la pasiva está activa, recibe un 10% menos de daño
        }
        if (getVida() < 0) { setVida(0); } // Nos aseguramos de que la vida nunca sea menor que 0
    }

    public void desgastarEscudo(float receivedTotalDamage) {
        escudo -= receivedTotalDamage;  //Could also delete this function entirely and use it as default perderVida, but I will live it for clarity
        if (escudo < 0) {
            setVida(getVida() + escudo);  // Si el escudo no bloquea todo el daó, inflige el daño restante a la vida
        }
        escudoActivado = false;
        escudo = 0;
    }
    // Imprimir info del Guerrero
    @Override
    public String toString() {
        final String EstadisticasGuerrero = "Clase guerrero:\n" + "Vida: " + getVida() + " | Defensa " + getDefensa()
                + " | Daño: " + getDamage() + " | Bonus daño: " + getDamageBonus() + " | Velocidad de ataque: " + getVelocidadDeAtaqueInicial()
                + " | Energía: " + getEnergia() + " | Escudo: " + escudo + "\n";
        return EstadisticasGuerrero;
    }
	@Override
	public String getHabilidadUsada() {
		return habilidadUsada;
	}

}
