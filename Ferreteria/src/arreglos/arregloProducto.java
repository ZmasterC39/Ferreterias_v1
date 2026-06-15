package arreglos;

import java.util.ArrayList;

import clases.Producto;

public class arregloProducto {
	private ArrayList<Producto> lista;
	
	public arregloProducto() {
		lista = new ArrayList<>();
			adicionar(new Producto("P001", "INCLINOMETRO CON BASE INMANTADA JOHNSON", "JHONSON", 50, 5.33, 8.00));
			adicionar(new Producto("P002", "LOCTITE 495 X 28.3 GR", "LOCTITE", 20, 8.10, 9.15));
			adicionar(new Producto("P003", "MANOMETRO PARA GAS R22/R404A/R-410A", "UNIWELD", 10, 20.86, 27.45));
			adicionar(new Producto("P004", "TELUROMETRO 400 OHM(SERIE: H180064788)", "PRASEK", 30, 85.42, 106.77));
			adicionar(new Producto("P005", "ESCALERA 3 PASOS DE ALUMINIO", "TRUPER", 40, 16.77, 24.40));
	}
	public void adicionar(Producto p) {
		lista.add(p);
	}
	public Producto obtener(int i) {
		return lista.get(i);
	}
	public int tamaño() {
		return lista.size();
	}
	public void eliminar(int i) {
		lista.remove(i);
	}
	public void modificar(int i, Producto pr) {
		lista.set(i, pr);
	}
	public int buscar(String id) {
		for (int i = 0; i < tamaño(); i++) {
			if (obtener(i).getIdProducto().equalsIgnoreCase(id)) {
				return i;
			}
		}
		return -1;
	}
}
