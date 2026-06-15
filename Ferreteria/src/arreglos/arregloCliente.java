package arreglos;

import java.util.ArrayList;

import clases.Cliente;

public class arregloCliente {
	private ArrayList<Cliente> lista;
	
	public arregloCliente() {
		lista = new ArrayList<>();
		adicionar(new Cliente("CL001", "20514001783", "HIDROMEC INGENIEROS S.A.C.", "Av. Aviación 3985", "994711195"));
		adicionar(new Cliente("CL002", "20612208621", "HIDROMEC SERVICIOS S.A.C.", "Av. Aviación 3985", "994711195"));
		adicionar(new Cliente("CL003", "20102034148", "FERRETERIA LA PRIMAVERA S.A.", "Av. Almirante Miguel Grau 563", "(511) 717-2121"));
		adicionar(new Cliente("CL004", "20513779152", "ENERCOM S.A.", "Av. Ricardo Rivera Navarrete 757", "948461966"));
		adicionar(new Cliente("CL005", "20205746740", "IMPRESOR GRAFICO DEL SUR S.A.C.", "Av. Las Gaviotas 554", "(511) 467-3105"));
	}
	public void adicionar(Cliente c) {
		lista.add(c);
	}
	public int tamaño() {
		return lista.size();
	}
	public Cliente obtener (int i) {
		return lista.get(i);
	}
	public void eliminar(int posi) {
		lista.remove(posi);
	}
	public void modificar(int posi, Cliente nuevo) {
		lista.set(posi, nuevo);
	}
	public int buscar (String id) {
		for (int i = 0; i < lista.size(); i++) {
			if (lista.get(i).getIdCliente().equals(id)) {
				return i;
			}
		}
		return -1;
	}
}


