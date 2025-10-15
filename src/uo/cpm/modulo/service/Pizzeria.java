package uo.cpm.modulo.service;

import java.util.List;

import uo.cpm.modulo.model.Articulo;
import uo.cpm.modulo.model.Carta;
import uo.cpm.modulo.model.Comanda;
import uo.cpm.modulo.model.Juego;

public class Pizzeria {
	private Carta carta = new Carta();
	private Comanda comanda = new Comanda(carta.getArticulosPizza().length);
	private String identPizzaDia = "";
	public Pizzeria() {
		identPizzaDia = getPizzaDelDia().getCodigo();
		comanda.setCodigoPizzaDelDia(identPizzaDia);
	}

	public Articulo[] getArticulosCarta() {
		return carta.getArticulos();
	}
	
	public Articulo[] getArticulosPizza() {
		return carta.getArticulosPizza();
	}
	
	public Articulo getPizzaDelDia() {
		return getArticulosPizza()[comanda.getIndexPizzaDelDia()];
	}
	/**
	 *NOTA: SOLO USAR ESTE METDO SI Y SOLO SI SE VA A REALIZAR UNA NUEVA COMANDA;
	 *	ES DECIR, ENTRA UN NUEVO USUARIO A LA APLICACCIÓN, SI LO QUE SE QUIERE HACER 
	 *	ES REALIZAR UN NUEVO PEDIDO, NO USAR ESTE METODO
	 */
	public void nuevaComanda() {
		comanda.nuevaComanda();
		identPizzaDia = getPizzaDelDia().getCodigo();
		comanda.setCodigoPizzaDelDia(identPizzaDia);
	}

	public Articulo getArticulo(int i) {
		return carta.getArticulos()[i];
	}
	
	public void añadirAComanda(Articulo articulo, int unidades) {
		comanda.add(articulo, unidades);
	}
	
	public void eliminarDeComada(Articulo articulo, int unidades) {
		comanda.remove(articulo, unidades);
	}

	public Articulo getArticuloByCode(String codigo) {
		return carta.findArticuloByCode(codigo);
	}

	public List<Articulo> getComanda() {
		return comanda.getComanda();
	}

	public double getImporte() {
		return comanda.getImporte();
	}
	
	public Carta getCarta() {
		return carta;
	}

	public String getResumenComanda() {
		return comanda.getResumenComanda();
	}
	
	public boolean seHaJugado() {
		return comanda.isSeHaJugado();
	}
	
	public void  jugar() {
		comanda.juegoJuado();
	}

	public void reiniciarComanda() {
		comanda.reiniciarComanda();
		
	}

	public String getPremios(Juego juego) {
		return carta.getPremios(juego);
	}
	


	public String getResumen() {
		return comanda.getResumen();
	}
	public List<Articulo> getPremiosList(Juego juego){
		return carta.getPremiosList(juego);
	}
	public void grabarPedido(String obvservaciones, String codigo) {
		comanda.grabarPedido(obvservaciones, codigo);
	}
}
