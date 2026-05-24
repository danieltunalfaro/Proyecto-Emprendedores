package proyecto_emprendedores;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JButton;

public class tienda_empresa extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					tienda_empresa frame = new tienda_empresa();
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
	//YA ME CONECTÉ JEJ
	
	
	public tienda_empresa() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 361, 640);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblLogo = new JLabel("Logo Empresa");
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogo.setBounds(51, 45, 250, 72);
		contentPane.add(lblLogo);
		
		JLabel lblNomEmp = new JLabel("Nombre Empresa");
		lblNomEmp.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNomEmp.setBounds(51, 127, 115, 21);
		contentPane.add(lblNomEmp);
		
		JButton btnProd1 = new JButton("Producto");
		btnProd1.setBounds(33, 188, 104, 94);
		contentPane.add(btnProd1);
		
		JButton btnProd2 = new JButton("Producto 2");
		btnProd2.setBounds(33, 320, 104, 94);
		contentPane.add(btnProd2);
		
		JButton btnProd3 = new JButton("Producto 3");
		btnProd3.setBounds(33, 451, 104, 94);
		contentPane.add(btnProd3);
		
		JLabel lblNomProd = new JLabel("Nombre producto");
		lblNomProd.setHorizontalAlignment(SwingConstants.CENTER);
		lblNomProd.setBounds(185, 196, 85, 21);
		contentPane.add(lblNomProd);
		
		JLabel lblPrecio = new JLabel("Precio");
		lblPrecio.setHorizontalAlignment(SwingConstants.CENTER);
		lblPrecio.setBounds(147, 240, 85, 21);
		contentPane.add(lblPrecio);
		
		JLabel lblStock = new JLabel("Stock");
		lblStock.setHorizontalAlignment(SwingConstants.CENTER);
		lblStock.setBounds(242, 240, 85, 21);
		contentPane.add(lblStock);
		
		JLabel lblStock2 = new JLabel("Stock");
		lblStock2.setHorizontalAlignment(SwingConstants.CENTER);
		lblStock2.setBounds(242, 378, 85, 21);
		contentPane.add(lblStock2);
		
		JLabel lblPrecio2 = new JLabel("Precio");
		lblPrecio2.setHorizontalAlignment(SwingConstants.CENTER);
		lblPrecio2.setBounds(147, 378, 85, 21);
		contentPane.add(lblPrecio2);
		
		JLabel lblNomProd2 = new JLabel("Nombre producto");
		lblNomProd2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNomProd2.setBounds(185, 334, 85, 21);
		contentPane.add(lblNomProd2);
		
		JLabel lblStock3 = new JLabel("Stock");
		lblStock3.setHorizontalAlignment(SwingConstants.CENTER);
		lblStock3.setBounds(242, 509, 85, 21);
		contentPane.add(lblStock3);
		
		JLabel lblPrecio3 = new JLabel("Precio");
		lblPrecio3.setHorizontalAlignment(SwingConstants.CENTER);
		lblPrecio3.setBounds(147, 509, 85, 21);
		contentPane.add(lblPrecio3);
		
		JLabel lblNomProd3 = new JLabel("Nombre producto");
		lblNomProd3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNomProd3.setBounds(185, 465, 85, 21);
		contentPane.add(lblNomProd3);
		
		JButton btnAtras = new JButton("Atrás");
		btnAtras.setBounds(20, 15, 84, 20);
		contentPane.add(btnAtras);
// A CHAMBEAR
	}

}
