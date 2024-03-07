public class Juego {
    private int puntuacionP1;
    private int puntuacionP2;
    private Mano mano;
    private Equipo equipo1;
    private Equipo equipo2;
    private Baraja baraja;

    public Juego() {
        
        mano = new ArrayList<>();
        jugadores = new ArrayList<>();
        jugadores.add(1);
        jugadores.add(2);
        baraja = new ArrayList<>();
        // Debes inicializar la baraja con las cartas necesarias
    }

    public void jugar() {
        while (!hayGanador()) {
            barajar();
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
