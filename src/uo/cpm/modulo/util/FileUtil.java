package uo.cpm.modulo.util;

import java.io.*;
import java.util.*;

import uo.cpm.modulo.model.Articulo;



public abstract class FileUtil {

	public static void loadFile(String nombreFicheroEntrada, List<Articulo> listaCatalogo) {

		String linea;
		String[] datosArticulo = null;

		try {
			BufferedReader fichero = new BufferedReader(new FileReader(nombreFicheroEntrada));
			while (fichero.ready()) {
				linea = fichero.readLine();
				datosArticulo = linea.split("@");
				listaCatalogo.add(new Articulo(datosArticulo[0], datosArticulo[1], datosArticulo[2],
						datosArticulo[3].equals("SI"),datosArticulo[4],Float.parseFloat(datosArticulo[5])));
			}
			fichero.close();
		} catch (FileNotFoundException fnfe) {
			System.out.println("El archivo no se ha encontrado.");
		} catch (IOException ioe) {
			new RuntimeException("Error de entrada/salida.");
		}
	}
	
	public static void saveToFile(String name, String text) {
        try {
            // Crea el directorio si no existe
            File directory = new File("files/pedidos");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Escribe el contenido en el archivo
            BufferedWriter fichero = new BufferedWriter(new FileWriter("files/pedidos/" + name + ".txt"));
            fichero.write(text);
            fichero.close();
            System.out.println("Archivo guardado exitosamente en: files/pedidos/" + name + ".txt");
        } catch (IOException ioe) {
            System.out.println("Error de entrada/salida: " + ioe.getMessage());
        }
    }
	
	
	/*
	public static void saveToFile(Pedido pedido) {
		try {
			BufferedWriter fichero = new BufferedWriter(new FileWriter("files/" + pedido.getCodigo() + ".dat"));
			fichero.write(pedido.toString());
			fichero.close();
		}

		catch (FileNotFoundException fnfe) {
			System.out.println("El archivo no se ha podido guardar");
		} catch (IOException ioe) {
			new RuntimeException("Error de entrada/salida");
		}
	}
	*/
}
