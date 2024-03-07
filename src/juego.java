public class Juego {
    private int puntuacionP1;
    private int puntuacionP2;
    private Mano mano;
    private Equipo equipo1;
    private Equipo equipo2;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador jugador3;
    private Jugador jugador4;
    private Baraja baraja;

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
        while (!hayGanador()) {
            baraja.barajar();
            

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
    public void repartir(Jugador jugador, Baraja baraja) {
        for(int i = 0; i<4;i++){
            
        }
        jugador.recibirCarta(baraja[i])
    }
