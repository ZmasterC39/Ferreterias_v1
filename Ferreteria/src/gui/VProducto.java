package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import arreglos.arregloProducto;
import clases.Producto;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class VProducto extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField txtIdProducto;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JTextField txtDescripción;
	private JTextField txtMarca;
	private JTextField txtStock;
	private JTextField txtPC;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JButton btnBuscar;
	private JScrollPane scrollPane;
	private JLabel lblNewLabel_6;
	private JTextField txtPV;
	private JTable tblProductos;	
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
	public VProducto() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 850, 288);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			lblNewLabel = new JLabel("GESTIÓN DE PRODUCTOS");
			lblNewLabel.setForeground(new Color(53, 97, 198));
			lblNewLabel.setFont(new Font("Arial", Font.BOLD, 18));
			lblNewLabel.setBounds(135, 11, 247, 24);
			contentPane.add(lblNewLabel);
		}
		{
			lblNewLabel_1 = new JLabel("ID Producto:");
			lblNewLabel_1.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_1.setBounds(10, 51, 78, 14);
			contentPane.add(lblNewLabel_1);
		}
		{
			txtIdProducto = new JTextField();
			txtIdProducto.setColumns(10);
			txtIdProducto.setBounds(104, 48, 127, 20);
			contentPane.add(txtIdProducto);
		}
		{
			lblNewLabel_2 = new JLabel("Descripción:");
			lblNewLabel_2.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_2.setBounds(10, 82, 78, 14);
			contentPane.add(lblNewLabel_2);
		}
		{
			lblNewLabel_3 = new JLabel("Marca:");
			lblNewLabel_3.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_3.setBounds(10, 115, 78, 14);
			contentPane.add(lblNewLabel_3);
		}
		{
			lblNewLabel_4 = new JLabel("Stock:");
			lblNewLabel_4.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_4.setBounds(10, 144, 78, 14);
			contentPane.add(lblNewLabel_4);
		}
		{
			lblNewLabel_5 = new JLabel("Precio Costo:");
			lblNewLabel_5.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_5.setBounds(10, 177, 78, 14);
			contentPane.add(lblNewLabel_5);
		}
		{
			txtDescripción = new JTextField();
			txtDescripción.setColumns(10);
			txtDescripción.setBounds(104, 79, 212, 20);
			contentPane.add(txtDescripción);
		}
		{
			txtMarca = new JTextField();
			txtMarca.setColumns(10);
			txtMarca.setBounds(104, 112, 127, 20);
			contentPane.add(txtMarca);
		}
		{
			txtStock = new JTextField();
			txtStock.setColumns(10);
			txtStock.setBounds(104, 141, 127, 20);
			contentPane.add(txtStock);
		}
		{
			txtPC = new JTextField();
			txtPC.setColumns(10);
			txtPC.setBounds(104, 172, 127, 20);
			contentPane.add(txtPC);
		}
		{
			btnNewButton = new JButton("💾 Guardar");
			btnNewButton.addActionListener(this);
			btnNewButton.setBounds(328, 46, 110, 28);
			contentPane.add(btnNewButton);
		}
		{
			btnNewButton_1 = new JButton("✏️ Modificar");
			btnNewButton_1.addActionListener(this);
			btnNewButton_1.setBounds(568, 46, 120, 28);
			contentPane.add(btnNewButton_1);
		}
		{
			btnNewButton_2 = new JButton("🗑️ Eliminar");
			btnNewButton_2.addActionListener(this);
			btnNewButton_2.setBounds(698, 46, 103, 28);
			contentPane.add(btnNewButton_2);
		}
		{
			btnBuscar = new JButton("🔍 Buscar");
			btnBuscar.addActionListener(this);
			btnBuscar.setBounds(448, 46, 110, 28);
			contentPane.add(btnBuscar);
		}
		{
			scrollPane = new JScrollPane();
			scrollPane.setToolTipText("");
			scrollPane.setBounds(284, 115, 542, 128);
			contentPane.add(scrollPane);
			{
				tblProductos = new JTable();
				scrollPane.setViewportView(tblProductos);
			}
			String columnas[] = {
				    "ID",
				    "Descripción",
				    "Marca",
				    "Stock",
				    "P. Costo",
				    "P. Venta"
				};
			modelo = new DefaultTableModel(null, columnas);
			tblProductos.setModel(modelo);
			Listar();
		}
		{
			lblNewLabel_6 = new JLabel("Precio Venta");
			lblNewLabel_6.setFont(new Font("Arial", Font.BOLD, 11));
			lblNewLabel_6.setBounds(10, 206, 78, 14);
			contentPane.add(lblNewLabel_6);
		}
	{
			txtPV = new JTextField();
			txtPV.setColumns(10);
			txtPV.setBounds(104, 203, 127, 20);
			contentPane.add(txtPV);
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
	
	arregloProducto ap = new arregloProducto();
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
		for (int i = 0; i < ap.tamaño(); i++) {
			Producto p = ap.obtener(i);
			modelo.addRow(new Object[] {
					p.getIdProducto(),p.getDescripción(),p.getMarca(),p.getStock(),p.getPrecioCosto(),p.getPrecioVenta()
			});
		}
	}
	void Guardar() {
		Producto p = new Producto(txtIdProducto.getText(),txtDescripción.getText(),txtMarca.getText(),Integer.parseInt(txtStock.getText()),Double.parseDouble(txtPC.getText()),Double.parseDouble(txtPV.getText()));
	    ap.adicionar(p);
	    Listar();
	    Limpiar();
	}
	void Limpiar() {
		txtIdProducto.setText("");
	    txtDescripción.setText("");
	    txtMarca.setText("");
	    txtStock.setText("");
	    txtPC.setText("");
	    txtPV.setText("");
	    txtIdProducto.requestFocus();
	}
	void Modificar() {
		if (filaSeleccionada == -1) 
			return;
		Producto p = new Producto(txtIdProducto.getText(),txtDescripción.getText(),txtMarca.getText(),Integer.parseInt(txtStock.getText()),Double.parseDouble(txtPC.getText()),Double.parseDouble(txtPV.getText()));
		ap.modificar(filaSeleccionada, p);
		Listar();
		Limpiar();
		filaSeleccionada = -1;
	}
	void Eliminar() {
		if(filaSeleccionada == -1) {
	        JOptionPane.showMessageDialog(this, "Ingrese un producto a eliminar");
	        return;
	    }
	    ap.eliminar(filaSeleccionada);
	    Listar();
	    Limpiar();
	    filaSeleccionada = -1;   	
	}
	void Buscar() {
		String id = txtIdProducto.getText();
		int posi = ap.buscar(id);
		if (posi == -1) {
			JOptionPane.showMessageDialog(this, "Producto no encontrado");
				return;
		}
		Producto p = ap.obtener(posi);
		txtDescripción.setText(p.getDescripción());
	    txtMarca.setText(p.getMarca());
	    txtStock.setText(String.valueOf(p.getStock()));
	    txtPC.setText(String.valueOf(p.getPrecioCosto()));
	    txtPV.setText(String.valueOf(p.getPrecioVenta()));
	    filaSeleccionada = posi;
	    tblProductos.setRowSelectionInterval(posi, posi);
	    tblProductos.scrollRectToVisible(
	    		tblProductos.getCellRect(posi, 0, true));
	}
	public void mouseClicked(MouseEvent e) {	

	    filaSeleccionada = tblProductos.getSelectedRow();
	    txtIdProducto.setText(tblProductos.getValueAt(filaSeleccionada,0).toString());
	    txtDescripción.setText(tblProductos.getValueAt(filaSeleccionada,1).toString());
	    txtMarca.setText(tblProductos.getValueAt(filaSeleccionada,2).toString());
	    txtStock.setText(tblProductos.getValueAt(filaSeleccionada,3).toString());
	    txtPC.setText(tblProductos.getValueAt(filaSeleccionada,4).toString());
	    txtPV.setText(tblProductos.getValueAt(filaSeleccionada,5).toString());
	}
}
