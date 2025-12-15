import java.util.Random;

public class Asesino extends Roles
{
    // Instancias
    Random rand = new Random();
    private int probabilidadEsquiva;
    private int probabilidadGolpeCritico;
    private final int GOLPE_CRITICO;
    private boolean esquivaActiva;
    private String habilidadUsada;
    // Constructor padre + constructor de la clase Asesino
    public Asesino(Herramientas herramientaAsignada) {
        super(4f, 10, 50f, herramientaAsignada);
        probabilidadEsquiva = 10;
        probabilidadGolpeCritico = 5;
        GOLPE_CRITICO = 2;
        esquivaActiva = false;
    }
    // Menu de habilidades
    @Override
    public void elegirHabilidad(int indexHabilidad, Personajes enemigo) {
        boolean habildadValida = false;
        while (!habildadValida) {
            switch (indexHabilidad) {
                case 1:
                    if (getEnergia() < 10) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return;
                    }
                    habilidadUsada = "Ataque débil";
                    ataqueDebil(enemigo);
                    gastarEnergia(10);
                    habildadValida = true;
                    break;
                case 2:
                    if (getEnergia() < 20) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return;
                    }
                    habilidadUsada = "Ataque sorpresa";
                    ataqueSorpresa(enemigo);
                    gastarEnergia(20);
                    habildadValida = true;
                    break;
                case 3:
                    if (getEnergia() < 10) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return;
                    }
                    habilidadUsada = "Esquiva";
                    esquiva(); //TODO: un nombre que sea algo como bomba de humo que aumnente la probabilidad del ataqueSorpresa o aulguna idea diferente
                    gastarEnergia(10);
                    habildadValida = true;
                    break;
                case 4: // TODO:  Cada cierto daño infligido a un enemigo + daño resivido o cada ciertos turnos
                    habilidadUsada = "Habilidad especial";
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
        System.out.printf("1. Ataque débil  2. Ataque sorpresa  3. Esquiva  4. Habilidad especial   5. Descansar\n");
    }
    @Override
    public void pasiva() {
        float porcentajeVida = getVida() / getVIDA_MAXIMA();
        if (porcentajeVida == 0.50f) {
            probabilidadEsquiva = 30;
        } else {
            probabilidadEsquiva = 10;
        }
    }
    // Habilidades
    @Override
    public void ataqueDebil(Personajes enemigo) {
        var rolDelEnemigo = enemigo.rolPersonaje;
        if (rand.nextInt(100) < probabilidadGolpeCritico) { //5% probabilidad de golpe critico
        rolDelEnemigo.perderVida(getDamage() * GOLPE_CRITICO);
        } else {
            rolDelEnemigo.perderVida(getDamage());
        }
    }

    public void ataqueSorpresa(Personajes enemigo) {
        var rolDelEnemigo = enemigo.rolPersonaje;
        float totalDamage = getDamage() + (getDamage() * getDamageBonus());
        if (rand.nextInt(100) < probabilidadGolpeCritico) { //5% probabilidad de golpe critico o 50% con la habilidad especial
            rolDelEnemigo.perderVida(totalDamage * GOLPE_CRITICO);
        }else {
            rolDelEnemigo.perderVida (totalDamage);
        }
    }

    public void esquiva() {
        if (rand.nextInt (100) < probabilidadEsquiva) { // 10% de probabilidad de activar esquiva o 30% con la pasiva
            esquivaActiva = true;
        } else {
            esquivaActiva = false;
        }
    }

    @Override
    public void habilidadEspecial(Personajes enemigo) { //
        probabilidadGolpeCritico = 50;
        ataqueSorpresa(enemigo);
        probabilidadGolpeCritico = 5;
    }

    @Override
    public void perderVida(float receivedDamage) {
        if (!esquivaActiva) {
            setVida(getVida() - receivedDamage);  // Si no esquiva recive daño, si esquiva no recive daño
        }
        if (getVida() < 0) { setVida(0); } // Nos aseguramos de que la vida nunca sea menor que 0
    }
    // Info Asesino
@Override
    public String toString() {
        final String EstadisticasAsesino = "Clase asesino:\n" + "Vida: " + getVida() + " | Daño: " + getDamage()
                + " | Velocidad de ataque: " + getVelocidadDeAtaqueInicial() + " | Energía: "
                + getEnergia() + " | Probabilidad de esquiva: " + probabilidadEsquiva + " | Probabilidad de golpe critico: "
                + probabilidadGolpeCritico + " | Multiplicador de golpe critico: " + GOLPE_CRITICO + "\n";
        return EstadisticasAsesino;
    }
    
	@Override
	public String getHabilidadUsada() {
		return habilidadUsada;
	}
}
