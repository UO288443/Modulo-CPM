package uo.cpm.modulo.model;

public class Articulo {
	private String codigo;
	private String denomincacion;
	private String descripccion;
	private boolean intolerancias;
	private String categoria;
	private float precio;
	private int unidades = 0;
	
	
	
	public Articulo(String codigo, String denomincacion, String descripccion, boolean intolerancias, String categoria,
			float precio) {
		super();
		this.codigo = codigo;
		this.denomincacion = denomincacion;
		this.descripccion = descripccion;
		this.intolerancias = intolerancias;
		this.categoria = categoria;
		this.precio = precio;
	}
	public Articulo(Articulo articuloDelCatalogo) {
		this.codigo=articuloDelCatalogo.codigo;
		this.denomincacion=articuloDelCatalogo.denomincacion;
		this.descripccion=articuloDelCatalogo.descripccion;
		this.intolerancias=articuloDelCatalogo.intolerancias;
		this.categoria=articuloDelCatalogo.categoria;
		this.precio=articuloDelCatalogo.precio;
		this.unidades=articuloDelCatalogo.unidades;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getDenomincacion() {
		return denomincacion;
	}
	public void setDenomincacion(String denomincacion) {
		this.denomincacion = denomincacion;
	}
	public String getDescripccion() {
		return descripccion;
	}
	public void setDescripccion(String descripccion) {
		this.descripccion = descripccion;
	}
	public boolean isIntolerancias() {
		return intolerancias;
	}
	public void setIntolerancias(boolean intolerancias) {
		this.intolerancias = intolerancias;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public float getPrecio() {
		return precio;
	}
	public void setPrecio(float precio) {
		this.precio = precio;
	}
	
	public int getUnidades() {
		return unidades;
	}
	public void setUnidades(int unidades) {
		this.unidades = unidades;
	}
	
	@Override
	public String toString() {
		return "Articulo [codigo=" + codigo + ", denomincacion=" + denomincacion + ", descripccion=" + descripccion
				+ ", intolerancias=" + intolerancias + ", categoria=" + categoria + ", precio=" + precio + "]";
	}
	public String getInfo() {
		StringBuilder sb = new StringBuilder();

		sb.append(denomincacion + "\n");

		sb.append(descripccion + "\n");

		sb.append(precio + "€" + "\n");

		if (intolerancias) 
		    sb.append("Adaptar intolerancias: SI" + "\n");
		else 
		    sb.append("Adaptar intolerancias: NO" + "\n");



		return sb.toString();
	}
	public String stringResumen() {
		// TODO Auto-generated method stub
		return denomincacion+" Unidades: "+unidades;
	}
	
	
}
