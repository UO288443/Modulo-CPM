package uo.cpm.modulo.model;

import java.io.IOException;
import java.util.List;

import uo.cpm.modulo.util.ConfirmaReserva;

public class Reserva {
	private List<String[]> reservas;
	private static final String FILE_RESERVAS = "files/reservas.dat";
	private ConfirmaReserva cr = new ConfirmaReserva();
	private boolean tieneReserva = false;
	
	public Reserva() {
		try {
			reservas = cr.readAndDivideFile(FILE_RESERVAS);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public boolean tieneReserva(String dni, String code) {
		for (String[] strings : reservas) {
			System.out.println(strings[0].toString() + " " + strings[1].toString());
			if (dni.equals(strings[0]) && code.equals(strings[1])) {
				tieneReserva = true;
				break;
			}
		}
		return tieneReserva;
	}
	
	public void actualizaFichero(String dni, String code) {
		try {
			cr.deleteLineByDniAndCode(FILE_RESERVAS, dni, code);
			reservas = cr.readAndDivideFile(FILE_RESERVAS);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
}
