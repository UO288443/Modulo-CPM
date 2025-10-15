package uo.cpm.modulo.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ConfirmaReserva {

	public List<String[]> readAndDivideFile(String filePath) throws IOException {
        List<String[]> result = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("@")) { // Verificar que la línea contiene '@'
                    String[] parts = line.split("@", 2); // Dividir en dos partes
                    result.add(parts);
                } else {
                    System.err.println("Línea inválida (sin '@'): " + line);
                }
            }
        }

        return result;
    }

    public void deleteLineByDniAndCode(String filePath, String dni, String code) throws IOException {
        List<String> linesToKeep = new ArrayList<>();

        // Leer todas las líneas y filtrar las que no coincidan con DNI y código
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.equals(dni + "@" + code)) {
                    linesToKeep.add(line);
                }
            }
        }

        // Sobrescribir el archivo con las líneas restantes
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String line : linesToKeep) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
}
