package Main;

import java.util.ArrayList;
import java.util.List;

public class Seleccion {

    private String HorarioJuego;
    private List<Jugador> jugadores;
    private Pais Pais;

    public Seleccion() {
        this.HorarioJuego = "Desconocido";
        this.jugadores = new ArrayList<>();
    }

    public Seleccion(String HorarioJuego, Pais Pais, int NoPersonas) {
        this.Pais = Pais;
        jugadores = new ArrayList<>();
        this.HorarioJuego = HorarioJuego;
    }

    public void AgregarJugador(String Nombre, int Edad, String DPI, String PosicionJuego, int Numero) {
        Jugador NuevoJugador = new Jugador(Nombre, Edad, DPI, PosicionJuego, Numero);
        this.jugadores.add(NuevoJugador);
    }

    public String getHorarioJuego() {
        return HorarioJuego;
    }

    public void setHorarioJuego(String HorarioJuego) {
        this.HorarioJuego = HorarioJuego;
    }

    @Override
    public String toString() {
        return "Seleccion{\n"
                + "HorarioJuego: " + HorarioJuego + "\n"
                + '}';
    }

}
