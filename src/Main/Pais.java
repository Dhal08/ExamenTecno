package Main;

import java.util.List;
import java.util.ArrayList;

public class Pais {

    private String NombrePais;
    private String PosicionRanking;
    private List<Seleccion> Selecciones;

    public Pais() {
        this.NombrePais = "Desconocido";
        this.PosicionRanking = "Desconocido";
        this.Selecciones = new ArrayList<>();
    }

    public void AgregarSeleccion(Seleccion Seleccion) {
        this.Selecciones.add(Seleccion);
    }

    public Pais(String NombrePais, String PosicionRanking) {
        this.NombrePais = NombrePais;
        this.PosicionRanking = PosicionRanking;
        this.Selecciones = new ArrayList<>();
    }

    public List<Seleccion> getSelecciones() {
        return Selecciones;
    }

    public String getNombrePais() {
        return NombrePais;
    }

    public void setNombrePais(String NombrePais) {
        this.NombrePais = NombrePais;
    }

    public String getPosicion() {
        return PosicionRanking;
    }

    public void setPosicion(String PosicionRanking) {
        this.PosicionRanking = PosicionRanking;
    }

    @Override
    public String toString() {
        return "--- Pais ---\n"
                + "NombrePais: " + NombrePais + "\n"
                + "PosicionRanking: " + PosicionRanking + "\n"
                + "Selección: " + Selecciones + "\n";
    }

}
