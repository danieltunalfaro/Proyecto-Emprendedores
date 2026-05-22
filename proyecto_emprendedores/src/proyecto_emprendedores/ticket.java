package proyecto_emprendedores;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;

public class ticket extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ticket frame = new ticket();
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
	public ticket() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 361, 640);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTicket = new JLabel("Ticket de venta");
		lblTicket.setHorizontalAlignment(SwingConstants.CENTER);
		lblTicket.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblTicket.setBounds(71, 27, 188, 35);
		contentPane.add(lblTicket);
		
		JLabel lblNoTicket = new JLabel("No. Ticket");
		lblNoTicket.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNoTicket.setBounds(55, 90, 106, 24);
		contentPane.add(lblNoTicket);
		
		JLabel lblNumero = new JLabel("12345");
		lblNumero.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNumero.setBounds(171, 90, 106, 24);
		contentPane.add(lblNumero);
		
		JLabel lblProducto = new JLabel("Producto");
		lblProducto.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblProducto.setBounds(55, 135, 106, 24);
		contentPane.add(lblProducto);
		
		JLabel lblCantidad = new JLabel("Cantidad");
		lblCantidad.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblCantidad.setBounds(55, 180, 106, 24);
		contentPane.add(lblCantidad);
		
		JLabel lblNomprod = new JLabel("Chicharron");
		lblNomprod.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNomprod.setBounds(171, 135, 106, 24);
		contentPane.add(lblNomprod);
		
		JLabel lblCantprod = new JLabel("12345");
		lblCantprod.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblCantprod.setBounds(171, 180, 106, 24);
		contentPane.add(lblCantprod);
		
		JLabel lblSubtotal = new JLabel("Subtotal");
		lblSubtotal.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblSubtotal.setBounds(55, 225, 106, 24);
		contentPane.add(lblSubtotal);
		
		JLabel lblTotal = new JLabel("Total");
		lblTotal.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblTotal.setBounds(55, 271, 106, 24);
		contentPane.add(lblTotal);
		
		JLabel lblsubcant = new JLabel("$$$$");
		lblsubcant.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblsubcant.setBounds(171, 225, 106, 24);
		contentPane.add(lblsubcant);
		
		JLabel lbltotcant = new JLabel("$$$$");
		lbltotcant.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lbltotcant.setBounds(171, 271, 106, 24);
		contentPane.add(lbltotcant);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.setBounds(122, 335, 84, 20);
		contentPane.add(btnSalir);

	}

}
