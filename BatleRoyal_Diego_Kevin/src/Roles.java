public abstract class Roles implements IComportamientoRol
{
    // Instancias
    private float damage;
    private float damageBonus;
    private int velocidadDeAtaqueInicial;
    private int velocidadDeAtaque;
    private float vida;
    private float defensa;
    private final float VIDA_MAXIMA;
    private float energia;
    private float probabilidadRepetirTurno;
    // Constructor
    protected Roles (float damage, int velocidadDeAtaque, float vida, Herramientas herramientaAsignada) {
        this.damage = damage;
        float completeDamage = getDamage() + herramientaAsignada.getDamage();
        setDamage(completeDamage);
        this.velocidadDeAtaque = velocidadDeAtaque;
        VIDA_MAXIMA = vida;
        setVida(VIDA_MAXIMA);
        velocidadDeAtaqueInicial = velocidadDeAtaque;
        setDefensa(0.0f);
        energia = 100;
        setDamageBonus(0.10f);
        //pasivaActiva = false;
    }
    // Gastar y regenerar energía
    public void gastarEnergia (float energiaGastada) {
        energia -= energiaGastada;
        if (energia < 0) { energia = 0; }
    }
    public void descansar(float energiaRegenerada) {

        energia += energiaRegenerada;
        if (energia > 100) { energia = 100; }
    }
    public void calcularProbabilidadRepetirTurno() {

        try {
            probabilidadRepetirTurno = getVelocidadDeAtaque() / 100;
            setVelocidadDeAtaque(getVelocidadDeAtaque() - 2);
        } catch (ArithmeticException e) { e.printStackTrace(); }
        if (getVelocidadDeAtaque() < 0) {
            setVelocidadDeAtaque(0);
        }
    }
    //Seters
    protected void setVelocidadDeAtaque (int velocidadDeAtaque) { this.velocidadDeAtaque = velocidadDeAtaque; }
    protected void setDamage (float damage) { this.damage = damage; }
    protected void setDamageBonus (float damageBonus) { this.damageBonus = damageBonus; }
    protected void setVida (float vida) { this.vida = vida; }
    protected void setDefensa (float defensa) { this.defensa = defensa; }
    protected void setEnergia(float energia) {this.energia = energia; }
    // geters
    protected float getDamage() { return damage; }
    protected float getDamageBonus() { return damageBonus; }
    protected int getVelocidadDeAtaque(){ return velocidadDeAtaque; }
    protected  float getVida(){ return vida; }
    protected float getDefensa() { return defensa; }
    protected float getVIDA_MAXIMA() { return VIDA_MAXIMA; }
    protected float getEnergia() { return energia; }
    public float getProbabilidadRepetirTurno() { return probabilidadRepetirTurno; }
    protected int getVelocidadDeAtaqueInicial() { return velocidadDeAtaqueInicial; }
	public String getHabilidadUsada() {
		// TODO Auto-generated method stub
		return null;
	}
}
