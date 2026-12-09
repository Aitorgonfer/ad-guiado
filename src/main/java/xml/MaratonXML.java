package xml;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class MaratonXML {

	public static void main(String[] args) throws TransformerException {
		String rutaArchivo = "saludo.xml";
		
		try {
			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder db = dbFactory.newDocumentBuilder();
			Document d = db.newDocument();
			
			Element raiz = d.createElement("mensaje");
			raiz.setAttribute("idioma", "es");
			d.appendChild(raiz);
			
			Element textoElemento = d.createElement("texto");
			textoElemento.setTextContent("¡Hola, Mundo desde XML!");
			raiz.appendChild(textoElemento);
			
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
            DOMSource fuente = new DOMSource(d);
            StreamResult resultado = new StreamResult(new File(rutaArchivo));
            transformer.transform(fuente, resultado);

            System.out.println(">> ¡Archivo XML escrito con éxito en disco!\n");
			
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		}
		
		try {
            System.out.println(">> Leyendo el archivo XML...");
            File archivo = new File(rutaArchivo);

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            Document documento = dBuilder.parse(archivo);

            documento.getDocumentElement().normalize();

            Element raiz = documento.getDocumentElement();
            String idioma = raiz.getAttribute("idioma");

            NodeList listaTextos = documento.getElementsByTagName("texto");
            String contenidoTexto = listaTextos.item(0).getTextContent();

            System.out.println("Atributo idioma de la raíz: " + idioma);
            System.out.println("Contenido de la etiqueta <texto>: " + contenidoTexto);

        } catch (Exception e) {
            e.printStackTrace();
        }
	}
}
