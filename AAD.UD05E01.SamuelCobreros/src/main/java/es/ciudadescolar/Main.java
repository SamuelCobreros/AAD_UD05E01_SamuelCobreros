package es.ciudadescolar;
import java.io.File;
import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main 
{
    private static final Logger LOG = LoggerFactory.getLogger(Main.class);
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dime el nombre del equipo");
        String equipo = "barcelona";

        File jsonPartidos = new File("season-1819.json");
        if(!jsonPartidos.exists()){
            LOG.warn("El fichero json no existe:"+jsonPartidos.getAbsolutePath());
        }else{
            EstadisticasEquipo estadisticas = JsonManager.parsearJson(jsonPartidos, equipo);
            LOG.info("Las estadísticas de los partidos se ha creado correctamente");

            String nombreArchivo = "AAD_UD05P01_JSON_"+equipo+"_Samuel_cobreros.json";

            File salida = new File(nombreArchivo);

            JsonManager.jsonResumen(estadisticas,salida);

        }

        
        
    }
}
