package uo.cpm.modulo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import uo.cpm.modulo.util.FileUtil;



public class Carta {
	private static final String FICHERO_ARTICULOS = "files/carta.dat";
	private List<Articulo> listaArticulos = null;

	public Carta() {
		listaArticulos = new ArrayList<Articulo>();
		cargarArticulos();
	}

	private void cargarArticulos() {
		FileUtil.loadFile(FICHERO_ARTICULOS, listaArticulos);
	}

	public Articulo[] getArticulos() {
		Articulo[] articulos = listaArticulos.toArray(new Articulo[listaArticulos.size()]);
		return articulos;
	}
	
	public Articulo[] getArticulosPizza() {
		List<Articulo> listaArticulosPizza = new ArrayList<>();
		for (Articulo articulo : listaArticulos) {
			if(articulo.getCategoria().equals("Pizza"))
				listaArticulosPizza.add(articulo);
		}
		
		Articulo[] articulos = listaArticulosPizza.toArray(new Articulo[listaArticulosPizza.size()]);
		return articulos;
	}
	
	public Articulo[] getArticulosBebida() {
		List<Articulo> listaArticulosPizza = new ArrayList<>();
		for (Articulo articulo : listaArticulos) {
			if(articulo.getCategoria().equals("Bebida"))
				listaArticulosPizza.add(articulo);
		}
		
		Articulo[] articulos = listaArticulosPizza.toArray(new Articulo[listaArticulosPizza.size()]);
		return articulos;
	}
	
	public Articulo[] getArticulosEnsalada() {
		List<Articulo> listaArticulosPizza = new ArrayList<>();
		for (Articulo articulo : listaArticulos) {
			if(articulo.getCategoria().equals("Ensalada"))
				listaArticulosPizza.add(articulo);
		}
		
		Articulo[] articulos = listaArticulosPizza.toArray(new Articulo[listaArticulosPizza.size()]);
		return articulos;
	}

	
	public Articulo[] getArticulosEntrante() {
		List<Articulo> listaArticulosPizza = new ArrayList<>();
		for (Articulo articulo : listaArticulos) {
			if(articulo.getCategoria().equals("Entrante"))
				listaArticulosPizza.add(articulo);
		}
		
		Articulo[] articulos = listaArticulosPizza.toArray(new Articulo[listaArticulosPizza.size()]);
		return articulos;
	}
	
	public Articulo[] getArticulosPan() {
		List<Articulo> listaArticulosPizza = new ArrayList<>();
		for (Articulo articulo : listaArticulos) {
			if(articulo.getCategoria().equals("Pan"))
				listaArticulosPizza.add(articulo);
		}
		
		Articulo[] articulos = listaArticulosPizza.toArray(new Articulo[listaArticulosPizza.size()]);
		return articulos;
	}
	
	public Articulo[] getArticulosPasta() {
		List<Articulo> listaArticulosPizza = new ArrayList<>();
		for (Articulo articulo : listaArticulos) {
			if(articulo.getCategoria().equals("Pasta"))
				listaArticulosPizza.add(articulo);
		}
		
		Articulo[] articulos = listaArticulosPizza.toArray(new Articulo[listaArticulosPizza.size()]);
		return articulos;
	}
	
	public Articulo[] getArticulosPostre() {
		List<Articulo> listaArticulosPizza = new ArrayList<>();
		for (Articulo articulo : listaArticulos) {
			if(articulo.getCategoria().equals("Postre"))
				listaArticulosPizza.add(articulo);
		}
		
		Articulo[] articulos = listaArticulosPizza.toArray(new Articulo[listaArticulosPizza.size()]);
		return articulos;
	}
	
	public List<Articulo> getListaArticulos() {
		return listaArticulos;
	}

	public Articulo findArticuloByCode(String codigo) {
		for (Articulo articulo : listaArticulos) {
			if(articulo.getCodigo().equals(codigo))
				return articulo;
		}
		return new Articulo(null);
	}

	public String getPremios(Juego juego) {
	    StringBuilder premios = new StringBuilder();
	    Random rand = new Random();
	    
	    if (juego.getPizza() > 0) {
	        Articulo[] pizzas = getArticulosPizza();
	        if (pizzas.length > 0) {
	            int randomIndex = rand.nextInt(pizzas.length);
	            premios.append("pizza: ")
	                   .append(pizzas[randomIndex].getDenomincacion())
	                   .append(" - ")
	                   .append(juego.getPizza())
	                   .append(" unidades\n");
	        }
	    }
	    
	    if (juego.getEntrante() > 0) {
	        Articulo[] entrantes = getArticulosEntrante();
	        if (entrantes.length > 0) {
	            int randomIndex = rand.nextInt(entrantes.length);
	            premios.append("entrante: ")
	                   .append(entrantes[randomIndex].getDenomincacion())
	                   .append(" - ")
	                   .append(juego.getEntrante())
	                   .append(" unidades\n");
	        }
	    }
	    
	    if (juego.getEnsalada() > 0) {
	        Articulo[] ensaladas = getArticulosEnsalada();
	        if (ensaladas.length > 0) {
	            int randomIndex = rand.nextInt(ensaladas.length);
	            premios.append("ensalada: ")
	                   .append(ensaladas[randomIndex].getDenomincacion())
	                   .append(" - ")
	                   .append(juego.getEnsalada())
	                   .append(" unidades\n");
	        }
	    }
	    
	    if (juego.getPostre() > 0) {
	        Articulo[] postres = getArticulosPostre();
	        if (postres.length > 0) {
	            int randomIndex = rand.nextInt(postres.length);
	            premios.append("postre: ")
	                   .append(postres[randomIndex].getDenomincacion())
	                   .append(" - ")
	                   .append(juego.getPostre())
	                   .append(" unidades\n");
	        }
	    }
	    
	    if (juego.getBebida() > 0) {
	        Articulo[] bebidas = getArticulosBebida();
	        if (bebidas.length > 0) {
	            int randomIndex = rand.nextInt(bebidas.length);
	            premios.append("bebida: ")
	                   .append(bebidas[randomIndex].getDenomincacion())
	                   .append(" - ")
	                   .append(juego.getBebida())
	                   .append(" unidades\n");
	        }
	    }
	    
	    return premios.length() > 0 ? premios.toString().trim() : null;
	}
	
	public List<Articulo> getPremiosList(Juego juego) {
	    List<Articulo> premios = new ArrayList<>();
	    Random rand = new Random();

	    if (juego.getPizza() > 0) {
	        Articulo[] pizzas = getArticulosPizza();
	        if (pizzas.length > 0) {
	            int randomIndex = rand.nextInt(pizzas.length);
	            premios.add(pizzas[randomIndex]);
	        }
	    }

	    if (juego.getEntrante() > 0) {
	        Articulo[] entrantes = getArticulosEntrante();
	        if (entrantes.length > 0) {
	            int randomIndex = rand.nextInt(entrantes.length);
	            premios.add(entrantes[randomIndex]);
	        }
	    }

	    if (juego.getEnsalada() > 0) {
	        Articulo[] ensaladas = getArticulosEnsalada();
	        if (ensaladas.length > 0) {
	            int randomIndex = rand.nextInt(ensaladas.length);
	            premios.add(ensaladas[randomIndex]);
	        }
	    }

	    if (juego.getPostre() > 0) {
	        Articulo[] postres = getArticulosPostre();
	        if (postres.length > 0) {
	            int randomIndex = rand.nextInt(postres.length);
	            premios.add(postres[randomIndex]);
	        }
	    }

	    if (juego.getBebida() > 0) {
	        Articulo[] bebidas = getArticulosBebida();
	        if (bebidas.length > 0) {
	            int randomIndex = rand.nextInt(bebidas.length);
	            premios.add(bebidas[randomIndex]);
	        }
	    }

	    return premios.isEmpty() ? null : premios;
	}

	public List<Articulo> getArticulosCategoria(String nombre) {
		List<Articulo> ret = new ArrayList<>();
		for(Articulo a:listaArticulos) {
			if(a.getCategoria().equals(nombre))
				ret.add(a);
		}
		return ret;
	}

}
