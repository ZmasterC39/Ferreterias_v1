package gui;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import java.awt.Component;
import javax.swing.Box;
import javax.swing.border.LineBorder;
import java.awt.Panel;
import javax.swing.JEditorPane;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import arreglos.arregloCliente;
import clases.Cliente;
import clases.Proveedor;

import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;


public class VCliente extends JFrame implements ActionListener, MouseListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private DefaultTableModel modelo;
	
	private int filaSeleccionada = -1;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField txtIdCliente;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JTextField txtNombre;
	private JTextField txtRuc;
	private JTextField txtDirección;
	private JTextField txtTeléfono;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JButton btnBuscar;
	private JScrollPane scrollPane;
	private JTable tblClientes;

	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		// Nuevo: se redirige el arranque a la ventana principal para centralizar la navegacion.
		VPrincipal.abrirAplicacion();
	}

	/**
	 * Create the frame.
	 */
	public VCliente() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 780, 258);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			lblNewLabel = new JLabel("GESTIÓN DE CLIENTES");
			lblNewLabel.setForeground(new Color(53, 97, 198));
			lblNewLabel.setFont(new Font("Arial", Font.BOLD, 18));
			lblNewLabel.setBounds(135, 11, 210, 24);
			contentPane.add(lblNewLabel);
		}
		{
			lblNewLabel_1 = new JLabel("ID Proveedor:");
			lblNewLabel_1.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_1.setBounds(10, 51, 78, 14);
			contentPane.add(lblNewLabel_1);
		}
		{
			txtIdCliente = new JTextField();
			txtIdCliente.setColumns(10);
			txtIdCliente.setBounds(104, 48, 127, 20);
			contentPane.add(txtIdCliente);
		}
		{
			lblNewLabel_2 = new JLabel("Nombre:");
			lblNewLabel_2.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_2.setBounds(10, 82, 78, 14);
			contentPane.add(lblNewLabel_2);
		}
		{
			lblNewLabel_3 = new JLabel("RUC:");
			lblNewLabel_3.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_3.setBounds(10, 115, 78, 14);
			contentPane.add(lblNewLabel_3);
		}
		{
			lblNewLabel_4 = new JLabel("Dirección:");
			lblNewLabel_4.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_4.setBounds(10, 144, 78, 14);
			contentPane.add(lblNewLabel_4);
		}
		{
			lblNewLabel_5 = new JLabel("Teléfono:");
			lblNewLabel_5.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_5.setBounds(10, 177, 78, 14);
			contentPane.add(lblNewLabel_5);
		}
		{
			txtNombre = new JTextField();
			txtNombre.setColumns(10);
			txtNombre.setBounds(104, 79, 127, 20);
			contentPane.add(txtNombre);
		}
		{
			txtRuc = new JTextField();
			txtRuc.setColumns(10);
			txtRuc.setBounds(104, 112, 127, 20);
			contentPane.add(txtRuc);
		}
		{
			txtDirección = new JTextField();
			txtDirección.setColumns(10);
			txtDirección.setBounds(104, 141, 127, 20);
			contentPane.add(txtDirección);
		}
		{
			txtTeléfono = new JTextField();
			txtTeléfono.setColumns(10);
			txtTeléfono.setBounds(104, 172, 127, 20);
			contentPane.add(txtTeléfono);
		}
		{
			btnNewButton = new JButton("💾 Guardar");
			btnNewButton.addActionListener(this);
			btnNewButton.setBounds(249, 52, 110, 28);
			contentPane.add(btnNewButton);
		}
		{
			btnNewButton_1 = new JButton("✏️ Modificar");
			btnNewButton_1.addActionListener(this);
			btnNewButton_1.setBounds(489, 52, 120, 28);
			contentPane.add(btnNewButton_1);
		}
		{
			btnNewButton_2 = new JButton("🗑️ Eliminar");
			btnNewButton_2.addActionListener(this);
			btnNewButton_2.setBounds(619, 52, 103, 28);
			contentPane.add(btnNewButton_2);
		}
		{
			btnBuscar = new JButton("🔍 Buscar");
			btnBuscar.addActionListener(this);
			btnBuscar.setBounds(369, 52, 110, 28);
			contentPane.add(btnBuscar);
		}
		{
			scrollPane = new JScrollPane();
			scrollPane.setToolTipText("");
			scrollPane.setBounds(259, 91, 482, 118);
			contentPane.add(scrollPane);
			{
				tblClientes = new JTable();
				scrollPane.setViewportView(tblClientes);
			}
		}
				{
					String columnas[] = {
							"ID",
							"Nombres",
						    "RUC",
						    "Dirección",
						    "Teléfono"
						};
					modelo = new DefaultTableModel(null, columnas);
					tblClientes.setModel(modelo);
					Listar();
				}
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton_2) {
			do_btnNewButton_2_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton_1) {
			do_btnNewButton_1_actionPerformed(e);
		}
		if (e.getSource() == btnBuscar) {
			do_btnBuscar_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	arregloCliente ac = new arregloCliente();	
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		Guardar();
	}
	
	protected void do_btnBuscar_actionPerformed(ActionEvent e) {
		Buscar();
	}
	protected void do_btnNewButton_1_actionPerformed(ActionEvent e) {
		Modificar();
	}
	protected void do_btnNewButton_2_actionPerformed(ActionEvent e) {
		Eliminar();
	}
	void Listar()
	{
		modelo.setRowCount(0);
		for (int i = 0; i < ac.tamaño(); i++) {
			Cliente c = ac.obtener(i);
			modelo.addRow(new Object[] {c.getIdCliente(),c.getNombre(),c.getRuc(),c.getDirección(),c.getTeléfono()
			});
		}
	}
	void Guardar() {
		Cliente c = new Cliente(txtIdCliente.getText(),txtNombre.getText(),txtRuc.getText(),txtDirección.getText(),txtTeléfono.getText());
		ac.adicionar(c);
		Listar();
		Limpiar();	
	}
	void Limpiar() {
		txtIdCliente.setText("");
		 txtNombre.setText("");
		 txtRuc.setText("");
		 txtDirección.setText("");
		 txtTeléfono.setText("");
		 txtNombre.requestFocus();
	}
	void Modificar() {
		if (filaSeleccionada == -1) {
			return;
		}
		Cliente c = new Cliente(txtIdCliente.getText(),txtNombre.getText(),txtRuc.getText(), txtDirección.getText(), txtTeléfono.getText());
		ac.modificar(filaSeleccionada, c);
		Listar();
		Limpiar();
		filaSeleccionada = -1;
	}
	void Eliminar() {
		if(filaSeleccionada == -1) {
	        JOptionPane.showMessageDialog(this, "Ingrese un cliente a eliminar");
	        return;
	    }
	    ac.eliminar(filaSeleccionada);
	    Listar();
	    Limpiar();
	    filaSeleccionada = -1;   	    	
	}
	void Buscar() {
		String id = txtIdCliente.getText();
		int posi = ac.buscar(id);
		if (posi == -1) {
			JOptionPane.showMessageDialog(this, "Cliente no encontrado");
				return;
		}
		Cliente c = ac.obtener(posi);
		txtIdCliente.setText(c.getIdCliente());
		txtNombre.setText(c.getNombre());
	    txtRuc.setText(c.getRuc());
	    txtDirección.setText(c.getDirección());
	    txtTeléfono.setText(c.getTeléfono());
	    
	    filaSeleccionada = posi;
	    tblClientes.setRowSelectionInterval(posi, posi);
	    tblClientes.scrollRectToVisible(
	    		tblClientes.getCellRect(posi, 0, true));
	}
	public void mouseClicked(MouseEvent e) {
	}
	public void mouseEntered(MouseEvent e) {
	}
	public void mouseExited(MouseEvent e) {
	}
	public void mousePressed(MouseEvent e) {
	}
	public void mouseReleased(MouseEvent e) {
	}
}
