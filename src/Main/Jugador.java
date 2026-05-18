package Main;

public class Jugador extends Persona {

    private int Numero;
    private String PosicionJuego;

    public Jugador() {
        super();
        this.Numero = 0;
        this.PosicionJuego = "Desconocido";
    }

    public Jugador(String Nombre, int Edad, String DPI, String PosicionJuego, int Numero) {
        super(Nombre, Edad, DPI);
        this.Numero = Numero;
        this.PosicionJuego = PosicionJuego;
    }

    public int getNumero() {
        return Numero;
    }

    public void setNumero(int Numero) {
        this.Numero = Numero;
    }

    public String getPosiciónJuego() {
        return PosicionJuego;
    }

    public void setPosiciónJuego(String PosiciónJuego) {
        this.PosicionJuego = PosiciónJuego;
    }

    @Override
    public String toString() {
        return "--- Jugador ---\n"
                + "Nombre: " + super.getNombre() + "\n"
                + "Edad: " + super.getEdad() + "\n"
                + "DPI: " + super.getDPI() + "\n"
                + "Numero: " + Numero + "\n"
                + "PosicionJuego = " + PosicionJuego + "\n";
    }

}
