package proyecto_emprendedores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class conecta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			//Conectarse a la base de datos
		   // Connection MyConn = DriverManager.getConnection("jdbc: mysql://localhost:8889/tienda","root","");
		    String url1 = "jdbc:postgresql://aws-1-us-east-1.pooler.supabase.com:6543/postgres?user=postgres.yaqytpxuzmgdguobxpyk&password=AOLA220511azcorraseba";
            String user = "postgres.yaqytpxuzmgdguobxpyk";
            String password ="AOLA220511azcorraseba";

            Connection MyConn = DriverManager.getConnection(url1, user, password);
            
            System.out.println("Conexion exitosa");
            
		    Statement myStmt  = MyConn.createStatement();
		    //Ejecuto el query o consulta a la bd
		    ResultSet myRs=  myStmt.executeQuery("select * from negocio");
		    //Proceso lo resultados
		    while(myRs.next()) {
		    	  System.out.println(myRs.getString("nom_negocio")+" "+myRs.getString("clabe"));
		    }
	     }
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
