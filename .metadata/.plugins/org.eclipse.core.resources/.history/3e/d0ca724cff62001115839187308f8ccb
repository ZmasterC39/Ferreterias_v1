package arreglos;

import java.util.ArrayList;

import clases.Proveedor;

public class arregloProveedor {
	private ArrayList<Proveedor> lista;
	
	public arregloProveedor() {
		lista = new ArrayList<>();
			adicionar(new Proveedor("PR001", "Corporación Quimica Milsa SRL", "20100234561", "Av. Industrial 450","945123784"));
	        adicionar(new Proveedor("PR002", "Ferreteria El Toro S.A.C.", "20556127394", "Jr. Libertad 789", "981245763"));
	        adicionar(new Proveedor("PR003", "Importaciones Lima Marina S.A.", "20334812659", "Av. Argentina 1020", "994512367"));
	        adicionar(new Proveedor("PR004", "Distribuidora San Ignacio S.R.L.", "20497135246", "Av. Las Malvinas 512", "962148753"));
	        adicionar(new Proveedor("PR005", "Servicios Electricos del Sur", "20159846321", "Calle Los Ficus 234", "974125863"));
	}
	
	public void adicionar(Proveedor pr) {
		lista.add(pr);
	}
	public int tamaño () {
		return lista.size();
	}
	public Proveedor obtener(int i) {
		return lista.get(i);
	}
	public void eliminar(int i) {
		lista.remove(i);
	}
	public void modificar(int posi, Proveedor nuevo) {
		lista.set(posi, nuevo);
	}
	public int buscar(String id) {
		for (int i = 0; i < lista.size(); i++) {
			if (lista.get(i).getIdProveedor().equalsIgnoreCase(id)) {
				return i;
			}
		}
		return -1;
	}
}
