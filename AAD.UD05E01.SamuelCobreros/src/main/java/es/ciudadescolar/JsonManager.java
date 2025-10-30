package es.ciudadescolar;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonManager{
    private static final Logger LOG = LoggerFactory.getLogger(JsonManager.class);
    private static ObjectMapper mapper = new ObjectMapper();

    public static EstadisticasEquipo parsearJson(File fichero, String nombreEquipo){
        EstadisticasEquipo estadisticas = new EstadisticasEquipo();
        estadisticas.setEquipo(nombreEquipo);

        if(!fichero.exists()){
            LOG.warn("El fichero Json no existe:"+fichero.getAbsolutePath());
            return estadisticas;
        }
        if(!fichero.canRead()){
            LOG.warn("El fichero Json no es legible:"+fichero.getAbsolutePath());
            return estadisticas;
        }
        try{
            JsonNode raiz = mapper.readTree(fichero);
            Iterator<JsonNode> partidos = raiz.elements();
            
            while(partidos.hasNext()){
                JsonNode partido = partidos.next();

                String local = partido.get("HomeTeam").asText();
                String visitante = partido.get("AwayTeam").asText();

                boolean esLocal = nombreEquipo.equals(local);
                boolean esVisitante = nombreEquipo.equals(visitante);

                if(esLocal || esVisitante){
                    String division = partido.get("Div").asText();
                    String fecha = partido.get("Date").asText();
                    int rojasVisitante = partido.get("AR").asInt();
                    int amarillasVisitante = partido.get("AY").asInt();
                    int amarillasLocal = partido.get("HY").asInt();
                    int rojasLocal = partido.get("HR").asInt();
                    int golesVisitante = partido.get("FTAG").asInt();
                    int golesLocal = partido.get("FTHG").asInt();

                    estadisticas.setDivision(division);
                    if(esLocal){
                        estadisticas.setGolesAFavor(estadisticas.getGolesAFavor()+golesLocal);
                        estadisticas.setGolesEnContra(estadisticas.getGolesEnContra()+golesVisitante);
                        estadisticas.setTarjetasAmarillas(estadisticas.getTarjetasAmarillas()+amarillasLocal);
                        estadisticas.setTarjetasRojas(estadisticas.getTarjetasRojas()+rojasLocal);
                    }else if(esVisitante){
                        estadisticas.setGolesAFavor(estadisticas.getGolesAFavor()+golesVisitante);
                        estadisticas.setGolesEnContra(estadisticas.getGolesEnContra()+golesLocal);
                        estadisticas.setTarjetasAmarillas(estadisticas.getTarjetasAmarillas()+amarillasVisitante);
                        estadisticas.setTarjetasRojas(estadisticas.getTarjetasRojas()+rojasVisitante);
                    }
                    String adversario = null;
                    if(esLocal){
                        adversario = partido.get("AwayTeam").asText();
                    }else if(esVisitante){
                        adversario = partido.get("HomeTeam").asText();
                    }
                    String resultado = golesLocal+"-"+golesVisitante;

                    Partido p = new Partido(adversario, fecha, esLocal, resultado);

                    if((esLocal && golesLocal > golesVisitante) || (esVisitante && golesLocal < golesVisitante)){
                        estadisticas.getVictorias().add(p);
                    }else if(golesLocal == golesVisitante){
                        estadisticas.getEmpates().add(p);
                    }else{
                        estadisticas.getDerrotas().add(p);
                    }
                }

            }


        }catch (IOException e) {
            LOG.error("Error al parsear el JSON: " + e.getMessage());
        }

        return estadisticas;
    }
    public static void jsonResumen(EstadisticasEquipo est, File fichero){

        try{
            mapper.writerWithDefaultPrettyPrinter().writeValue(fichero, est);
            LOG.info("Resumen de partidos JSON creado:" + fichero.getAbsolutePath());
        }catch(StreamWriteException | DatabindException e) {
            LOG.error("Error durante la escritura JSON:" + e.getMessage());
        } catch (IOException e) {
            LOG.error("Error durante la escritura JSON:" + e.getMessage());
        }
    }

}
