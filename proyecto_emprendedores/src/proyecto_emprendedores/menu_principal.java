package proyecto_emprendedores;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class menu_principal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_Buscar;
	private JButton btnBuscar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					menu_principal frame = new menu_principal();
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
	public menu_principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 361, 640);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnPerfil = new JButton("New button");
		btnPerfil.setBounds(25, 23, 40, 37);
		contentPane.add(btnPerfil);
		
		textField_Buscar = new JTextField();
		textField_Buscar.setBounds(119, 28, 158, 27);
		contentPane.add(textField_Buscar);
		textField_Buscar.setColumns(10);
		
		btnBuscar = new JButton("New button");
		btnBuscar.setBounds(287, 23, 40, 37);
		contentPane.add(btnBuscar);
		
		JButton btnEmpresa1 = new JButton("Empresa 1");
		btnEmpresa1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnEmpresa1.setBounds(25, 110, 130, 113);
		contentPane.add(btnEmpresa1);
		
		JButton btnEmpresa2 = new JButton("Empresa 2");
		btnEmpresa2.setBounds(186, 110, 130, 113);
		contentPane.add(btnEmpresa2);
		
		JLabel lblNombreEmp = new JLabel("Empresa 1");
		lblNombreEmp.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreEmp.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNombreEmp.setBounds(45, 233, 88, 27);
		contentPane.add(lblNombreEmp);
		
		JLabel lblNombreEmp2 = new JLabel("Empresa 2");
		lblNombreEmp2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreEmp2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNombreEmp2.setBounds(208, 233, 88, 27);
		contentPane.add(lblNombreEmp2);
		
		JLabel lblFacultad1 = new JLabel("Facultad 1");
		lblFacultad1.setHorizontalAlignment(SwingConstants.CENTER);
		lblFacultad1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblFacultad1.setBounds(45, 270, 88, 27);
		contentPane.add(lblFacultad1);
		
		JLabel lblFacultad2 = new JLabel("Facultad 2");
		lblFacultad2.setHorizontalAlignment(SwingConstants.CENTER);
		lblFacultad2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblFacultad2.setBounds(208, 270, 88, 27);
		contentPane.add(lblFacultad2);
		
		JButton btnEmpresa1_1 = new JButton("Empresa 1");
		btnEmpresa1_1.setBounds(25, 315, 130, 113);
		contentPane.add(btnEmpresa1_1);
		
		JButton btnEmpresa1_2 = new JButton("Empresa 1");
		btnEmpresa1_2.setBounds(186, 315, 130, 113);
		contentPane.add(btnEmpresa1_2);
		
		JLabel lblNombreEmp3 = new JLabel("Empresa 3");
		lblNombreEmp3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreEmp3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNombreEmp3.setBounds(45, 438, 88, 27);
		contentPane.add(lblNombreEmp3);
		
		JLabel lblNombreEmp4 = new JLabel("Empresa 4");
		lblNombreEmp4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreEmp4.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNombreEmp4.setBounds(208, 438, 88, 27);
		contentPane.add(lblNombreEmp4);
		
		JLabel lblFacultad3 = new JLabel("Facultad 3");
		lblFacultad3.setHorizontalAlignment(SwingConstants.CENTER);
		lblFacultad3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblFacultad3.setBounds(45, 475, 88, 27);
		contentPane.add(lblFacultad3);
		
		JLabel lblFacultad = new JLabel("Facultad 4");
		lblFacultad.setHorizontalAlignment(SwingConstants.CENTER);
		lblFacultad.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblFacultad.setBounds(208, 475, 88, 27);
		contentPane.add(lblFacultad);

	}
}
