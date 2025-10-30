package es.ciudadescolar;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.*;

public class XmlManager{

    private static final Logger LOG = LoggerFactory.getLogger(XmlManager.class);

    public static Map<String, String> parsearDefinicionAtributos(File fichero){

        Map<String, String> definiciones = new HashMap<>();

        if(!fichero.exists()){
            LOG.warn("El fichero XML no existe:"+fichero.getAbsolutePath());
        }
        if(!fichero.canRead()){
            LOG.warn("El fichero XML no es legible:"+fichero.getAbsolutePath());
        }

        try{
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            
            Document documento = builder.parse(fichero);

            NodeList listaAtributos = documento.getElementsByTagName("atributo");

            for(int i=0;i<listaAtributos.getLength();i++){
                Node nodo = listaAtributos.item(i);
                if(nodo.getNodeType() == Node.ELEMENT_NODE){
                    Element elemento = (Element) nodo;
                    String nombre = elemento.getAttribute("name");
                    String valor = elemento.getAttribute("value");
                    definiciones.put(nombre, valor);
                }
            }
            LOG.info("Cargadas las definiciones del XML");

        }catch(Exception e){
            LOG.error("Error al parsear el XML"+ e.getMessage());
        }

        return definiciones;
    }

}
