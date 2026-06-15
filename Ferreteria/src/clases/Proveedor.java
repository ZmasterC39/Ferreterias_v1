package clases;

public class Proveedor {
	private String idProveedor, nombre, RUC, dirección, teléfono;
	
	public Proveedor(String idProveedor, String nombre, String rUC, String dirección, String teléfono) {
		this.idProveedor = idProveedor;
		this.nombre = nombre;
		RUC = rUC;
		this.dirección = dirección;
		this.teléfono = teléfono;
	}
	public String getIdProveedor() {
		return idProveedor;
	}
	public void setIdProveedor(String idProveedor) {
		this.idProveedor = idProveedor;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getRUC() {
		return RUC;
	}
	public void setRUC(String rUC) {
		RUC = rUC;
	}
	public String getDirección() {
		return dirección;
	}
	public void setDirección(String dirección) {
		this.dirección = dirección;
	}
	public String getTeléfono() {
		return teléfono;
	}
	public void setTeléfono(String teléfono) {
		this.teléfono = teléfono;
	}
}
