
public class Barbaro extends Roles{
	private Boolean salvaVida;
	private String habilidadUsada;
	protected Barbaro(Herramientas herramientaAsignada) {
		super(20f, 3, 100f, herramientaAsignada);
		salvaVida = true;
	}

	@Override
	public void elegirHabilidad(int indexHabilidad, Personajes enemigo) {
		boolean habildadValida = false;
        while (!habildadValida) {
            switch (indexHabilidad) {
                case 1:
                    if (getEnergia() < 50) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return;
                    }
                    habilidadUsada = "Ataque débil";
                    ataqueDebil(enemigo);
                    gastarEnergia(50);
                    habildadValida = true;
                    break;
                case 2:
                    if (getEnergia() < 80) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return;
                    }
                    habilidadUsada = "Ataque fuerte";
                    gastarEnergia(80);
                    habildadValida = true;
                    break;
                case 3:
                    if (getEnergia() < 10) {
                        System.out.printf("No tienes energía suficiente como para realizar esta habilidad\n");
                        return;
                    }
                    habilidadUsada = "Habilidad especial";
                    habilidadEspecial(enemigo);
                    gastarEnergia(10);
                    habildadValida = true;
                    break;
                case 4:
                	if (getVida() <= 1) {
                        System.out.printf("Tienes demasiada vida (solo se puede usar a 1 de vida)\n");
                        return;
                    }
                	habilidadUsada = "Último esfuerzo";
                	ultimoEsfuerzo(enemigo);
                    setEnergia(0);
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
		System.out.printf("1. Ataque débil  2. Ataque fuerte  3. Habilidad especial  4. Último esfuerzo   5. Descansar\n");
		
	}

	@Override
	public void pasiva() {
		float porcentajeVida = getVida();
		float vidaActual;
		float damage;
		// Dependiendo de su porcentaje de vida consigue más daño
		if(porcentajeVida <= 1f) {
			damage = 4f;
			setVelocidadDeAtaque(8);
			setDamageBonus(damage);
		}else if(porcentajeVida >= 2f && porcentajeVida <= 20f) {
			damage = 3f;
			setVelocidadDeAtaque(6);
			setDamageBonus(damage);
		}else if(porcentajeVida >= 21f && porcentajeVida <= 50f) {
			damage = 2f;
			setVelocidadDeAtaque(4);
			setDamageBonus(damage);
		}else if(porcentajeVida >= 51f && porcentajeVida <= 80f) {
			damage = 1.5f;
			setDamageBonus(damage);
		}else {
			damage = 1f;
			setDamageBonus(damage);
		}
		
		// Puede sobrevivir a 1 de vida solo una vez
		if(getVida() <= 0 && salvaVida) {
			vidaActual = 1f;
			setVida(vidaActual);
			salvaVida = false;
		}
		
	}

	@Override
	 public void ataqueDebil(Personajes enemigo) {
        var rolDelEnemigo = enemigo.rolPersonaje;
        float totalDamage = getDamage() + (getDamage() * getDamageBonus());
        rolDelEnemigo.perderVida(totalDamage);
    }
	
    public void ataqueFuerte(Personajes enemigo) {
        var rolDelEnemigo = enemigo.rolPersonaje;
        float totalDamage = getDamage() + (getDamage() * getDamageBonus()) + 20;
        rolDelEnemigo.perderVida(totalDamage);
    }

	@Override
	public void habilidadEspecial(Personajes enemigo) {
		// Debufo a stats enemigos
		var rolDelEnemigo = enemigo.rolPersonaje;
		rolDelEnemigo.setDefensa(getDefensa() - 5);
		rolDelEnemigo.setDamageBonus(getDamageBonus() - 5);
		
	}
	
	public void ultimoEsfuerzo(Personajes enemigo) {
		var rolDelEnemigo = enemigo.rolPersonaje;
		float totalDamage = getDamage() + ((getDamage() + 7) * getDamageBonus());
        rolDelEnemigo.perderVida(totalDamage);
		
	}

	@Override
	public void perderVida(float damageReceived) {
		setVida(getVida() - damageReceived);  
        if (getVida() < 0) { setVida(0); } // Nos aseguramos de que la vida nunca sea menor que 0
		
	}
	
	public String toString() {
		float totalDamageBonus = (getDamage() * getDamageBonus());
        final String EstadisticasBarbaro = "Clase Barbaro:\n" + "Vida: " + getVida() + " | Daño: " + getDamage()
                + " | Bonus total de daño: " + totalDamageBonus + " | Velocidad de ataque: " + getVelocidadDeAtaque() + " | Energía: "
                + getEnergia();
        return String.format(EstadisticasBarbaro);
	}

	@Override
	public String getHabilidadUsada() {
		return habilidadUsada;
	}

}
