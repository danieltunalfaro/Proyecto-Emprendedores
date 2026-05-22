package proyecto_emprendedores;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;

public class compra extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					compra frame = new compra();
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
	public compra() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 361, 640);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nombre Producto");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(97, 47, 136, 34);
		contentPane.add(lblNewLabel);
		
		JButton btnAtras2 = new JButton("Atrás");
		btnAtras2.setBounds(23, 10, 84, 20);
		contentPane.add(btnAtras2);
		
		JLabel lblCantidad = new JLabel("Cantidad");
		lblCantidad.setHorizontalAlignment(SwingConstants.CENTER);
		lblCantidad.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblCantidad.setBounds(23, 125, 136, 34);
		contentPane.add(lblCantidad);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(199, 133, 56, 20);
		contentPane.add(comboBox);
		
		JLabel lblMtodoDePago = new JLabel("Método de pago");
		lblMtodoDePago.setHorizontalAlignment(SwingConstants.CENTER);
		lblMtodoDePago.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblMtodoDePago.setBounds(35, 192, 136, 34);
		contentPane.add(lblMtodoDePago);
		
		JRadioButton rdbtnEfectivo = new JRadioButton("Efectivo");
		rdbtnEfectivo.setBounds(57, 232, 102, 20);
		contentPane.add(rdbtnEfectivo);
		
		JRadioButton rdbtnCredito = new JRadioButton("Crédito");
		rdbtnCredito.setBounds(184, 232, 102, 20);
		contentPane.add(rdbtnCredito);
		
		JLabel lblSubtotal = new JLabel("Subtotal:");
		lblSubtotal.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtotal.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblSubtotal.setBounds(35, 283, 136, 34);
		contentPane.add(lblSubtotal);
		
		JLabel lblSubTCant = new JLabel("$$$$");
		lblSubTCant.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubTCant.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblSubTCant.setBounds(177, 283, 136, 34);
		contentPane.add(lblSubTCant);
		
		JLabel lblTotal = new JLabel("Total:");
		lblTotal.setHorizontalAlignment(SwingConstants.CENTER);
		lblTotal.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblTotal.setBounds(35, 347, 136, 34);
		contentPane.add(lblTotal);
		
		JLabel lblTotCant = new JLabel("$$$$");
		lblTotCant.setHorizontalAlignment(SwingConstants.CENTER);
		lblTotCant.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblTotCant.setBounds(177, 347, 136, 34);
		contentPane.add(lblTotCant);
		
		JButton btnPagar = new JButton("Pagar");
		btnPagar.setBounds(113, 421, 120, 34);
		contentPane.add(btnPagar);

	}
}
