package clases;

public class Producto {
	private String IdProducto, descripción, marca;
	private int stock;
	private double precioCosto, precioVenta;
	
	public Producto(String idProducto, String descripción, String marca, int stock, double precioCosto,
			double precioVenta) {
		IdProducto = idProducto;
		this.descripción = descripción;
		this.marca = marca;
		this.stock = stock;
		this.precioCosto = precioCosto;
		this.precioVenta = precioVenta;
	}
	public String getIdProducto() {
		return IdProducto;
	}

	public void setIdProducto(String idProducto) {
		IdProducto = idProducto;
	}

	public String getDescripción() {
		return descripción;
	}

	public void setDescripción(String descripción) {
		this.descripción = descripción;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public double getPrecioCosto() {
		return precioCosto;
	}

	public void setPrecioCosto(double precioCosto) {
		this.precioCosto = precioCosto;
	}

	public double getPrecioVenta() {
		return precioVenta;
	}

	public void setPrecioVenta(double precioVenta) {
		this.precioVenta = precioVenta;
	}
}
