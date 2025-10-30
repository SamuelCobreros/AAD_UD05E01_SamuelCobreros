package es.ciudadescolar;

import java.util.ArrayList;
import java.util.List;

public class EstadisticasEquipo{

    private String division;
    private String equipo;
    private int golesAFavor;
    private int golesEnContra;
    private int tarjetasAmarillas;
    private int tarjetasRojas;
    private List<Partido> derrotas = new ArrayList<>();
    private List<Partido> empates = new ArrayList<>();
    private List<Partido> victorias = new ArrayList<>();

    
    public String getDivision() {
        return division;
    }
    public void setDivision(String division) {
        this.division = division;
    }
    public String getEquipo() {
        return equipo;
    }
    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }
    public int getGolesAFavor() {
        return golesAFavor;
    }
    public void setGolesAFavor(int golesAFavor) {
        this.golesAFavor = golesAFavor;
    }
    public int getGolesEnContra() {
        return golesEnContra;
    }
    public void setGolesEnContra(int golesEnContra) {
        this.golesEnContra = golesEnContra;
    }
    public int getTarjetasAmarillas() {
        return tarjetasAmarillas;
    }
    public void setTarjetasAmarillas(int tarjetasAmarillas) {
        this.tarjetasAmarillas = tarjetasAmarillas;
    }
    public int getTarjetasRojas() {
        return tarjetasRojas;
    }
    public void setTarjetasRojas(int tarjetasRojas) {
        this.tarjetasRojas = tarjetasRojas;
    }
    public List<Partido> getDerrotas() {
        return derrotas;
    }
    public void setDerrotas(List<Partido> derrotas) {
        this.derrotas = derrotas;
    }
    public List<Partido> getEmpates() {
        return empates;
    }
    public void setEmpates(List<Partido> empates) {
        this.empates = empates;
    }
    public List<Partido> getVictorias() {
        return victorias;
    }
    public void setVictorias(List<Partido> victorias) {
        this.victorias = victorias;
    }

}