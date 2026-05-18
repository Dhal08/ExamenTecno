package Main;

public class Persona {

    protected String Nombre;
    protected int Edad;
    private String DPI;

    public Persona() {
        this.Nombre = "Desconocido";
        this.Edad = 0;
        this.DPI = "Desconocido";
    }

    public Persona(String Nombre, int Edad, String DPI) {
        this.Nombre = Nombre;
        this.Edad = Edad;
        this.DPI = DPI;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public int getEdad() {
        return Edad;
    }

    public void setEdad(int Edad) {
        this.Edad = Edad;
    }

    public String getDPI() {
        return DPI;
    }

    public void setDPI(String DPI) {
        this.DPI = DPI;
    }

    @Override
    public String toString() {
        return "Persona{" + "Nombre=" + Nombre + ", Edad=" + Edad + ", DPI=" + DPI + '}';
    }
}
