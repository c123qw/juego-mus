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
        jugador1 = new Jugador(equipo1);
        jugador3 = new Jugador(equipo1);
        jugador2 = new Jugador(equipo2);
        jugador4 = new Jugador(equipo2);    
        baraja = new Baraja();
        
    }

    public void jugar() {
        while (!hayGanador()) {
            baraja.barajar();
            repartir();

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

    public boolean hayGanador() {
        // Implementa la lógica para verificar si hay un ganador
        // Puedes utilizar las puntuaciones o cualquier otro criterio que hayas definido
        return false; // Reemplaza esto con la lógica real
    }
