package proyecto_emprendedores;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class registro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtCorreoElectrnico;
	private JTextField txtMatricula;
	private JTextField txtContrasea;
	private JTextField txtConfirmarContrasea;
	private JButton btnRegistro;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					registro frame = new registro();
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
	public registro() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 361, 640);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbltitulo = new JLabel("Regístrate");
		lbltitulo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lbltitulo.setBounds(133, 31, 79, 22);
		contentPane.add(lbltitulo);
				
		txtNombre = new JTextField();
		txtNombre.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				 if (txtNombre.getText().equals("Nombre")) {
			            txtNombre.setText("");
			        }
			}
		});
		
		txtNombre.setText("Nombre");
		txtNombre.setColumns(10);
		txtNombre.setBounds(73, 81, 202, 18);
		contentPane.add(txtNombre);
		
		txtApellido = new JTextField();
		txtApellido.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				 if (txtApellido.getText().equals("Apellido")) {
			            txtApellido.setText("");
			        }
			}
		});
		txtApellido.setText("Apellido");
		txtApellido.setColumns(10);
		txtApellido.setBounds(73, 118, 202, 18);
		contentPane.add(txtApellido);
		
		txtCorreoElectrnico = new JTextField();
		txtCorreoElectrnico.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				 if (txtCorreoElectrnico.getText().equals("Correo electrónico")) {
			            txtCorreoElectrnico.setText("");
			        }
			}
		});
		txtCorreoElectrnico.setText("Correo electrónico");
		txtCorreoElectrnico.setColumns(10);
		txtCorreoElectrnico.setBounds(73, 159, 202, 18);
		contentPane.add(txtCorreoElectrnico);
		
		txtMatricula = new JTextField();
		txtMatricula.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				 if (txtMatricula.getText().equals("Matrícula")) {
			            txtMatricula.setText("");
			        }
			}
		});
		txtMatricula.setText("Matrícula");
		txtMatricula.setColumns(10);
		txtMatricula.setBounds(73, 198, 202, 18);
		contentPane.add(txtMatricula);
		
		txtContrasea = new JTextField();
		txtContrasea.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				 if (txtContrasea.getText().equals("Contraseña")) {
			            txtContrasea.setText("");
			        }
			}
		});
		txtContrasea.setText("Contraseña");
		txtContrasea.setColumns(10);
		txtContrasea.setBounds(73, 239, 202, 18);
		contentPane.add(txtContrasea);
		
		txtConfirmarContrasea = new JTextField();
		txtConfirmarContrasea.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				 if (txtConfirmarContrasea.getText().equals("Confirmar contraseña")) {
			            txtConfirmarContrasea.setText("");
			        }
			}
		});
		txtConfirmarContrasea.setText("Confirmar contraseña");
		txtConfirmarContrasea.setColumns(10);
		txtConfirmarContrasea.setBounds(73, 282, 202, 18);
		contentPane.add(txtConfirmarContrasea);
		
		btnRegistro = new JButton("Registrate");
		btnRegistro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = txtNombre.getText();
				String apellido = txtApellido.getText();
				String correo = txtCorreoElectrnico.getText();
				String matricula = txtMatricula.getText();
				String prueba = txtContrasea.getText();
				String prueba2 = txtConfirmarContrasea.getText();
				if (prueba.equals(prueba2)) {
					String contraseña = prueba;
				}
				else {
					JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden");
				}
					
			}
		});
		btnRegistro.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnRegistro.setBounds(78, 321, 186, 23);
		contentPane.add(btnRegistro);

	}

}
