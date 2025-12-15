public class Partida {

	public static void main(String[] args) {
		int maxHerramientas = 5;
		AdministradorHerramientas adminHerramientas = new AdministradorHerramientas(maxHerramientas);
		for(int i = adminHerramientas.getCantidadHarmas(); i < maxHerramientas; i++) {
			adminHerramientas.generarHerramientas();
		}
		GestorDelJuego juego = new GestorDelJuego(adminHerramientas);
		CombatePorTurnos combate = new CombatePorTurnos(juego);
		Registros registro = new Registros();

		while(juego.getCantidadJugadores() != 0) {
			juego.seleccionarCaminos();
		}
		
		//adminHerramientas.mostrarHerramientas();
		
		registro.escribirHerramientasEnFichero(adminHerramientas.getListaHerramientas(), maxHerramientas);
		
		registro.escribirPersonajesEnFichero(juego.getListaJugadores(), juego.getJugador(), maxHerramientas);
		
		registro.escribirRegistroCombate(juego.getJugador(), combate.getEnemigoActivo(), combate.getContadorTurnos());
		
		
	}

}
