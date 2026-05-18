package Main;

public class Mundial {

    private String NombreMundi;
    private int Year;

    public Mundial() {
        this.NombreMundi = "Desconocido";
        this.Year = 0;
    }

    public Mundial(String NombreMundi, int Year) {
        this.NombreMundi = NombreMundi;
        this.Year = Year;
    }

    public String getNombreMundI() {
        return NombreMundi;
    }

    public void setNombreMundI(String NombreMundI) {
        this.NombreMundi = NombreMundI;
    }

    public int getYear() {
        return Year;
    }

    public void setYear(int Year) {
        this.Year = Year;
    }

    @Override
    public String toString() {
        return "--- Mundial ---\n"
                + "Nombre MundiaI: " + NombreMundi + "\n"
                + "Year: " + Year + "\n"
                + '}';
    }

}
