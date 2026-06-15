package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import arreglos.arregloCliente;
import arreglos.arregloProveedor;
import clases.Cliente;
import clases.Proveedor;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VProveedor extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField txtIdProveedor;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JTextField txtNombre;
	private JTextField txtRUC;
	private JTextField txtDirección;
	private JTextField txtTeléfono;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JButton btnBuscar;
	private JScrollPane scrollPane;
	private JTable tblProveedor;
	private JLabel lblListasDePr;
	private DefaultTableModel modelo;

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
	public VProveedor() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 780, 255);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			lblNewLabel = new JLabel("GESTIÓN DE PROVEEDORES");
			lblNewLabel.setForeground(new Color(53, 97, 198));
			lblNewLabel.setFont(new Font("Arial", Font.BOLD, 18));
			lblNewLabel.setBounds(135, 11, 267, 24);
			contentPane.add(lblNewLabel);
		}
		{
			lblNewLabel_1 = new JLabel("ID Proveedor:");
			lblNewLabel_1.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_1.setBounds(10, 51, 78, 14);
			contentPane.add(lblNewLabel_1);
		}
		{
			txtIdProveedor = new JTextField();
			txtIdProveedor.setBounds(104, 48, 127, 20);
			contentPane.add(txtIdProveedor);
			txtIdProveedor.setColumns(10);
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
			txtRUC = new JTextField();
			txtRUC.setColumns(10);
			txtRUC.setBounds(104, 112, 127, 20);
			contentPane.add(txtRUC);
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
				tblProveedor = new JTable();
				scrollPane.setViewportView(tblProveedor);
			}
			String columnas[] = {
					"ID",  
				    "Nombres",
				    "RUC",
				    "Dirección",
				    "Teléfono"
				};
			modelo = new DefaultTableModel(null, columnas);
			tblProveedor.setModel(modelo);
			apr = new arregloProveedor();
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
	arregloProveedor apr = new arregloProveedor();
	private int filaSeleccionada = -1;
	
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
	void Listar() {
		modelo.setRowCount(0);
		for (int i = 0; i < apr.tamaño(); i++) {
			Proveedor pr = apr.obtener(i);
			Object fila[] = {
					pr.getIdProveedor(),pr.getNombre(),pr.getRUC(),pr.getDirección(),pr.getTeléfono()
			};
			modelo.addRow(fila);
		}
	}
	void Guardar() {
		 Proveedor pr = new Proveedor(txtIdProveedor.getText(),txtNombre.getText(),txtRUC.getText(),txtDirección.getText(),txtTeléfono.getText());
		    apr.adicionar(pr);
		    Listar();
		    Limpiar();
	}
	void Limpiar() {
		txtIdProveedor.setText("");
	    txtNombre.setText("");
	    txtRUC.setText("");
	    txtDirección.setText("");
	    txtTeléfono.setText("");
	    txtIdProveedor.requestFocus();
	}
	void Modificar() {
		if (filaSeleccionada == -1) {
			return;
		}
		Proveedor p = new Proveedor(txtIdProveedor.getText(), txtNombre.getText(), txtRUC.getText(), txtDirección.getText(), txtTeléfono.getText());
		apr.modificar(filaSeleccionada, p);
		Listar();
		Limpiar();
		filaSeleccionada = -1;
	}
	void Eliminar() {
		if(filaSeleccionada == -1) {
	        JOptionPane.showMessageDialog(this, "Ingrese un producto a eliminar");
	        return;
	    }
	    apr.eliminar(filaSeleccionada);
	    Listar();
	    Limpiar();
	    filaSeleccionada = -1;   	    	
	}
	void Buscar() {
		String id = txtIdProveedor.getText();
		int posi = apr.buscar(id);
		if (posi == -1) {
			JOptionPane.showMessageDialog(this, "Proveedor no encontrado");
				return;
		}
		Proveedor p = apr.obtener(posi);
		txtNombre.setText(p.getNombre());
	    txtRUC.setText(p.getRUC());
	    txtDirección.setText(p.getDirección());
	    txtTeléfono.setText(p.getTeléfono());
	    
	    filaSeleccionada = posi;
	    tblProveedor.setRowSelectionInterval(posi, posi);
	    tblProveedor.scrollRectToVisible(
	    		tblProveedor.getCellRect(posi, 0, true));
	}
	
	protected void do_tblClientes_mouseClicked(MouseEvent e) {
		filaSeleccionada = tblProveedor.getSelectedRow();
		
		txtIdProveedor.setText(tblProveedor.getValueAt(filaSeleccionada, 0).toString());
		txtNombre.setText(tblProveedor.getValueAt(filaSeleccionada, 1).toString());
		txtRUC.setText(tblProveedor.getValueAt(filaSeleccionada, 2).toString());
	    txtDirección.setText(tblProveedor.getValueAt(filaSeleccionada, 3).toString());
	    txtTeléfono.setText(tblProveedor.getValueAt(filaSeleccionada, 4).toString());
	}
	
}
