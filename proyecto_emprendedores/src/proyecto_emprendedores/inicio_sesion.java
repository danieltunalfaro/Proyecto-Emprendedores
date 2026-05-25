package proyecto_emprendedores;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class inicio_sesion extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_Matricula;
	private JTextField textField_Contraseña;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					inicio_sesion frame = new inicio_sesion();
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
	public inicio_sesion() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 361, 640);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Logo app");
		lblNewLabel.setBounds(148, 24, 47, 33);
		contentPane.add(lblNewLabel);
		
		textField_Matricula = new JTextField();
		textField_Matricula.setBounds(115, 147, 117, 18);
		contentPane.add(textField_Matricula);
		textField_Matricula.setColumns(10);
		
		JLabel lblInicioSesion = new JLabel("Inicia tu sesión");
		lblInicioSesion.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblInicioSesion.setBounds(126, 81, 117, 18);
		contentPane.add(lblInicioSesion);
		
		JLabel lblMatricula = new JLabel("Matrícula");
		lblMatricula.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblMatricula.setBounds(148, 125, 54, 12);
		contentPane.add(lblMatricula);
		
		JLabel lblContraseña = new JLabel("Contraseña");
		lblContraseña.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblContraseña.setBounds(139, 183, 66, 12);
		contentPane.add(lblContraseña);
		
		textField_Contraseña = new JTextField();
		textField_Contraseña.setColumns(10);
		textField_Contraseña.setBounds(115, 205, 117, 18);
		contentPane.add(textField_Contraseña);
		
		JButton btnOlvidarContraseña = new JButton("¿Olvidaste tu contraseña?");
		btnOlvidarContraseña.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnOlvidarContraseña.setBounds(87, 303, 186, 23);
		contentPane.add(btnOlvidarContraseña);
		
		JButton btnInicioSesion = new JButton("Iniciar sesión");
		btnInicioSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int matricu = Integer.parseInt(textField_Matricula.getText());
				String contrase= textField_Contraseña.getText();
				conecta.iniciarSesion(matricu, contrase);
					
					
				
				
				
			}
		});
		btnInicioSesion.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnInicioSesion.setBounds(87, 260, 186, 23);
		contentPane.add(btnInicioSesion);
		
		JLabel lblregistro = new JLabel("¿No tienes una cuenta?");
		lblregistro.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblregistro.setBounds(118, 355, 125, 12);
		contentPane.add(lblregistro);
		
		JButton btnRegistro = new JButton("Registrate");
		btnRegistro.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnRegistro.setBounds(87, 387, 186, 23);
		contentPane.add(btnRegistro);

	}
}
