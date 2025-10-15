package uo.cpm.modulo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import uo.cpm.modulo.util.FileUtil;

public class Comanda {
	private int indexPizzaDelDia;
	private int numeroPizzasEnCarta;
	private List<Articulo> comanda = new ArrayList<>();
	private double importe;
	private String identificador;
	private boolean seHaJugado = false;
	private int numeroPedido = 0;

	public Comanda(int numeroPizzasEnCarta) {
		Random random = new Random();
		this.indexPizzaDelDia = random.nextInt(numeroPizzasEnCarta);
		this.numeroPizzasEnCarta = numeroPizzasEnCarta;

		inicializar();
	}

	public double getImporte() {
		return importe;
	}

	public void inicializar() {
		this.comanda = new ArrayList<>();
		this.importe = 0.0;
		this.numeroPedido++;
	}

	

	public int getIndexPizzaDelDia() {
		return indexPizzaDelDia;
	}

	public void nuevaComanda() {
		Random random = new Random();
		indexPizzaDelDia = random.nextInt(numeroPizzasEnCarta);
		seHaJugado = false;
		importe = 0;
		comanda = new ArrayList<>();
	}

	public void add(Articulo articuloDelCatalogo, int unidades) {
		Articulo articuloEnPedido = null;
		for (Articulo a : comanda) {
			if (a.getCodigo().equals(articuloDelCatalogo.getCodigo())) {
				articuloEnPedido = a;
				articuloEnPedido.setUnidades(articuloEnPedido.getUnidades() + unidades);
				break;
			}
		}

		if (articuloEnPedido == null) {
			articuloEnPedido = new Articulo(articuloDelCatalogo);
			articuloEnPedido.setUnidades(unidades);
			comanda.add(articuloEnPedido);
		}
		calcularImporte();
	}

	public void remove(Articulo articulo, int unidades) {
		Articulo articuloEnPedido = null;
		for (Articulo a : comanda)
			if (a.getCodigo().equals(articulo.getCodigo()))
				articuloEnPedido = a;

		if (articuloEnPedido != null) {
			int totalUnidades = articuloEnPedido.getUnidades() - unidades;
			if (totalUnidades <= 0)
				comanda.remove(articuloEnPedido);
			else
				articuloEnPedido.setUnidades(totalUnidades);

			calcularImporte();
		}
	}

	public void setCodigoPizzaDelDia(String id) {
		this.identificador = id;
	}

	private void calcularImporte() {
		importe = 0;
		for (Articulo a : comanda) {
			if (identificador.equals(a.getCodigo()))
				importe += (a.getPrecio() * 0.8) * a.getUnidades(); // descuento
			else
				importe += a.getPrecio() * a.getUnidades();
		}

	}

	public List<Articulo> getComanda() {
		return comanda;
	}

	public String getResumenComanda() {
		StringBuilder stringBuilder = new StringBuilder();

		for (Articulo articulo : comanda) {
			stringBuilder.append(articulo.stringResumen() + "\n");
		}
		stringBuilder.append("Total: " + importe + "€");
		return stringBuilder.toString();
	}

	public boolean isSeHaJugado() {
		return seHaJugado;
	}

	public void juegoJuado() {
		seHaJugado = true;
	}

	public void reiniciarComanda() {
		inicializar();
	}



	public String getResumen() {
		StringBuilder stringBuilder = new StringBuilder();
		for (Articulo articulo : comanda) {
			stringBuilder.append(
					articulo.getCodigo() + "@" + articulo.getDenomincacion() + "@" + articulo.getUnidades() + "\n");
		}
		return stringBuilder.toString();
	}

	public void grabarPedido(String obvservaciones, String codigo) {
		StringBuilder contenido = new StringBuilder();

		contenido.append(getResumen());
		contenido.append("\n");
		contenido.append(obvservaciones);
		
		String codigoPedido = codigo+"_C"+numeroPedido;
		FileUtil.saveToFile(codigoPedido, contenido.toString());
	}

}
