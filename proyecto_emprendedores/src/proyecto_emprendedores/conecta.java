package proyecto_emprendedores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JOptionPane;


public class conecta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}
	private static Connection MyConn;
	
	public static void conectarBD(){
		try {
			//Conectarse a la base de datos
		   // Connection MyConn = DriverManager.getConnection("jdbc: mysql://localhost:8889/tienda","root","");
		    String url1 = "jdbc:postgresql://aws-1-us-east-1.pooler.supabase.com:6543/postgres?user=postgres.yaqytpxuzmgdguobxpyk&password=AOLA220511azcorraseba";
            String user = "postgres.yaqytpxuzmgdguobxpyk";
            String password ="AOLA220511azcorraseba";

            MyConn = DriverManager.getConnection(url1, user, password);
            
            System.out.println("Conexion exitosa");
            
		    Statement myStmt  = MyConn.createStatement();
		   
		    
		    
	     }
		catch (Exception e) {
			e.printStackTrace();
		}
	}

public static void registroUsuarios(String matri,String contra, String correo) {
	conectarBD();
	String sql="Insert into usuarios(matricula,contra,correo) Values ('"+matri+" ',' " +contra+"','"+correo+"')";
	Statement stmt;
	int result;
	
	try {
	stmt= MyConn.createStatement();
	result=stmt.executeUpdate(sql);
}
	catch(SQLException e){
		System.out.println(e.getMessage());
	}
}
public static void iniciarSesion(int matri, String contra) {
	conectarBD();
	try {
		Statement myStmt;
		myStmt  = MyConn.createStatement();
		ResultSet myRs=  myStmt.executeQuery("select * from usuarios");
		while(myRs.next()) {
	    	// System.out.println(myRs.getString("nom_negocio")+" "+myRs.getString("clabe"));
		String matricula=myRs.getString("matricula");
		String contraseña=myRs.getString("contra");
		if(matricula.equals(matri)&&contraseña.equals(contra)) {
			JOptionPane.showConfirmDialog(null, "Sesión iniciada");
		}
	}
	}
	catch(SQLException e){
		System.out.println(e.getMessage());
		
						 }
									}
}
