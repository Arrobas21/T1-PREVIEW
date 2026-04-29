package gui;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import arreglo.ArregloTaxis;
import caso1.Taxi;

import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JDialog;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class V1 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea txtS;
	private JTextField txtP;
	private JTextField txtM;
	private JTextField txtK;
	private JLabel lblNewLabel;
	private JLabel lblM;
	private JLabel lblK;
	private JButton btnNewButton;
	private JButton btnReportar;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					V1 frame = new V1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public V1() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			txtS = new JTextArea();
			txtS.setBounds(10, 103, 416, 137);
			contentPane.add(txtS);
		}
		{
			txtP = new JTextField();
			txtP.setBounds(51, 10, 96, 18);
			contentPane.add(txtP);
			txtP.setColumns(10);
		}
		{
			txtM = new JTextField();
			txtM.setBounds(51, 38, 96, 18);
			contentPane.add(txtM);
			txtM.setColumns(10);
		}
		{
			txtK = new JTextField();
			txtK.setBounds(51, 75, 96, 18);
			contentPane.add(txtK);
			txtK.setColumns(10);
		}
		{
			lblNewLabel = new JLabel("P");
			lblNewLabel.setBounds(10, 13, 44, 12);
			contentPane.add(lblNewLabel);
		}
		{
			lblM = new JLabel("M");
			lblM.setBounds(10, 41, 44, 12);
			contentPane.add(lblM);
		}
		{
			lblK = new JLabel("K");
			lblK.setBounds(10, 81, 44, 12);
			contentPane.add(lblK);
		}
		{
			btnNewButton = new JButton("Adicionar");
			btnNewButton.addActionListener(this);
			btnNewButton.setBounds(161, 9, 84, 20);
			contentPane.add(btnNewButton);
		}
		{
			btnReportar = new JButton("Reportar");
			btnReportar.addActionListener(this);
			btnReportar.setBounds(161, 37, 84, 20);
			contentPane.add(btnReportar);
		}
		{
			btnNewButton_1 = new JButton("Modificar");
			btnNewButton_1.addActionListener(this);
			btnNewButton_1.setBounds(276, 9, 84, 20);
			contentPane.add(btnNewButton_1);
		}
		{
			btnNewButton_2 = new JButton("Consultar");
			btnNewButton_2.addActionListener(this);
			btnNewButton_2.setBounds(276, 37, 84, 20);
			contentPane.add(btnNewButton_2);
		}

	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton_2) {
			do_btnNewButton_2_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton_1) {
			do_btnNewButton_1_actionPerformed(e);
		}
		if (e.getSource() == btnReportar) {
			do_btnReportar_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	
	ArregloTaxis tax = new ArregloTaxis();
	
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		
		int placatxt = Integer.parseInt(txtP.getText());
		String marcatxt = txtM.getText();
		double kilometrajetxt = Double.parseDouble(txtM.getText());
		
		if (tax.Buscar(placatxt) != null) 
		{
			JOptionPane.showMessageDialog(null, "Ya existe el taxi");
			return;
		}
		
		Taxi nuevo = new Taxi(placatxt, marcatxt, kilometrajetxt);
		tax.Adicionar(nuevo);
		JOptionPane.showMessageDialog(null, "Taxi registrado");
		txtP.setText("");
		txtK.setText("");
		txtM.setText("");
	}
	
	
	
	protected void do_btnReportar_actionPerformed(ActionEvent e) {
		
		txtS.setText("");
		
		txtS.setText("PLACA\t\tMARCA\t\tKILOMETRAJE\n");
		txtS.append("==================================================\n");

		for (Taxi t : tax.getTax()) {

		    txtS.append(t.getPlaca() + "\t\t" + 
		                t.getModelo() + "\t\t" + 
		                t.getKilometraje() + "\n");
		}
		
		


		
	}
	protected void do_btnNewButton_1_actionPerformed(ActionEvent e) {
		int placatxt = Integer.parseInt(txtP.getText());

		Taxi encontrado = tax.Buscar(placatxt);

		if (encontrado != null) {
		    String nplaca = JOptionPane.showInputDialog("Ingrese nueva placa: ");
		    int nuevaplaca = Integer.parseInt(nplaca);
		    
		    String nmarca = JOptionPane.showInputDialog("Ingrese nueva marca: ");
		    
		    String nkm = JOptionPane.showInputDialog("Ingrese nuevo kilometraje: ");
		    double nuevokm = Double.parseDouble(nkm);

		    encontrado.setPlaca(nuevaplaca);
		    encontrado.setModelo(nmarca);
		    encontrado.setKilometraje(nuevokm);

		    JOptionPane.showMessageDialog(null, "Datos actualizados correctamente");
		} else {
		    JOptionPane.showMessageDialog(null, "Error: Taxi no encontrado");
		}
		
	}
	protected void do_btnNewButton_2_actionPerformed(ActionEvent e) {
		
		int placatxt = Integer.parseInt(txtP.getText());

		Taxi encontrado = tax.Buscar(placatxt);
		
		if (encontrado != null) 
		{
			
			txtS.setText("RESULTADO DE LA BÚSQUEDA:\n" +
                    "--------------------------\n" +
                    "Placa: " + encontrado.getPlaca() + "\n" +
                    "Marca: " + encontrado.getModelo() + "\n" +
                    "KM: " + encontrado.getKilometraje());
			
		}else {
		    JOptionPane.showMessageDialog(null, "Error: Taxi no encontrado");
		    txtS.setText("");
		}
		

	}
}
