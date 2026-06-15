package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class VPrincipal extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnClientes;
	private JButton btnProductos;
	private JButton btnProveedores;
	private JButton btnSalir;

	private VCliente ventanaClientes;
	private VProducto ventanaProductos;
	private VProveedor ventanaProveedores;

	public static void main(String[] args) {
		abrirAplicacion();
	}

	public static void abrirAplicacion() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VPrincipal frame = new VPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VPrincipal() {
		setTitle("Ferreteria G1");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 520, 320);
		setLocationRelativeTo(null);
		setResizable(false);

		contentPane = new JPanel();
		contentPane.setBackground(new Color(245, 247, 250));
		contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblTitulo = new JLabel("SISTEMA PRINCIPAL");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(32, 76, 157));
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
		lblTitulo.setBounds(110, 20, 280, 30);
		contentPane.add(lblTitulo);

		JLabel lblSubtitulo = new JLabel("Selecciona el modulo que deseas abrir");
		lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
		lblSubtitulo.setBounds(100, 55, 300, 20);
		contentPane.add(lblSubtitulo);

		btnClientes = new JButton("Abrir clientes");
		btnClientes.setFont(new Font("Arial", Font.BOLD, 13));
		btnClientes.setBounds(155, 95, 200, 36);
		btnClientes.addActionListener(this);
		contentPane.add(btnClientes);

		btnProductos = new JButton("Abrir productos");
		btnProductos.setFont(new Font("Arial", Font.BOLD, 13));
		btnProductos.setBounds(155, 142, 200, 36);
		btnProductos.addActionListener(this);
		contentPane.add(btnProductos);

		btnProveedores = new JButton("Abrir proveedores");
		btnProveedores.setFont(new Font("Arial", Font.BOLD, 13));
		btnProveedores.setBounds(155, 189, 200, 36);
		btnProveedores.addActionListener(this);
		contentPane.add(btnProveedores);

		btnSalir = new JButton("Salir");
		btnSalir.setFont(new Font("Arial", Font.BOLD, 13));
		btnSalir.setBounds(155, 236, 200, 30);
		btnSalir.addActionListener(this);
		contentPane.add(btnSalir);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnClientes) {
			abrirClientes();
		}
		if (e.getSource() == btnProductos) {
			abrirProductos();
		}
		if (e.getSource() == btnProveedores) {
			abrirProveedores();
		}
		if (e.getSource() == btnSalir) {
			dispose();
		}
	}

	private void abrirClientes() {
		if (ventanaClientes == null || !ventanaClientes.isDisplayable()) {
			ventanaClientes = new VCliente();
		}
		prepararVentanaEmergente(ventanaClientes);
	}

	private void abrirProductos() {
		if (ventanaProductos == null || !ventanaProductos.isDisplayable()) {
			ventanaProductos = new VProducto();
		}
		prepararVentanaEmergente(ventanaProductos);
	}

	private void abrirProveedores() {
		if (ventanaProveedores == null || !ventanaProveedores.isDisplayable()) {
			ventanaProveedores = new VProveedor();
		}
		prepararVentanaEmergente(ventanaProveedores);
	}

	private void prepararVentanaEmergente(JFrame ventana) {
		// Nuevo: las ventanas antiguas se reutilizan como emergentes para tocar lo menos posible su codigo.
		ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		ventana.setLocationRelativeTo(this);
		ventana.setVisible(true);
		ventana.toFront();
	}
}
