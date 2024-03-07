public class Juego {
    private int puntuacionP1;
    private int puntuacionP2;
    private Mano mano;
    private Equipo equipo1;
    private Equipo equipo2;
    private Baraja baraja;
    private static int pos_mano = 0;
    public static final int PUNTUACION_VICTORIA = 40;

    public Juego() {
        
        mano = new Mano();
        equipo1 = new Equipo();
        equipo2 = new Equipo();
        jugadores = new ArrayList<>();
        jugadores.add(new Jugador(equipo1));
        jugadores.add(new Jugador(equipo2));
        jugadores.add(new Jugador(equipo1));
        jugadores.add(new Jugador(equipo2));   
        baraja = new Baraja();
        
    }

    public void jugar() {
        while (!hayGanador(equipo1,equipo2)) {
            baraja.barajar();
            repartir(jugadores, baraja, pos_mano);

            String[] rondas = {"grande", "chica", "pares", "juego"};
            for (String ronda : rondas) {
                if (hayGanador()) {
                    break;
                } else {
                    actualizar(ronda);
                }
            }
        }
        // Puedes agregar aquí cualquier acción que desees realizar después de que se determina un ganador
    }
    public void repartir(List<Jugador> jugadores, Baraja baraja, pos_mano) {
        int j = pos_mano;
        for(int i = 0; i< Mano.MAX_CARTAS_MANO * jugadores.size();i++){
            jugadores.get(j).recibirCarta(baraja.repartirCarta());
            j++;
            if(j == 4){//significa que ya ha repartido una carta a cada jugador y volveria a empezar a repartir
                j = 0;
            }
        }
        
    }
    public boolean hayGanador(Equipo equipo1, Equipo equipo2){
        return equipo1.getPuntuacion() > PUNTUACION_VICTORIA || equipo2.getPuntuacion() > PUNTUACION_VICTORIA
    }
}
