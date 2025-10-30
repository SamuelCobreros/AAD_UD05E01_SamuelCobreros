package es.ciudadescolar;

public class Partido{

    private String adversario;
    private String fecha;
    private boolean local;
    private String resultado;


    public Partido(String adversario, String fecha, boolean local, String resultado) {
        this.adversario = adversario;
        this.fecha = fecha;
        this.local = local;
        this.resultado = resultado;
    }
    
    public String getAdversario() {
        return adversario;
    }
    public void setAdversario(String adversario) {
        this.adversario = adversario;
    }
    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public boolean isLocal() {
        return local;
    }
    public void setLocal(boolean local) {
        this.local = local;
    }
    public String getResultado() {
        return resultado;
    }
    public void setResultado(String resultado) {
        this.resultado = resultado;
    }


    
}
