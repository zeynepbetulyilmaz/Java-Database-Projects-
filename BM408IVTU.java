package BM408IVTU;

import java.sql.Connection; 
import java.sql.SQLException; 
import java.sql.Statement; 

public class BM408IVTU {
	public static void main(String[] args) 
			   throws ClassNotFoundException, SQLException 
			 { 
			  Connection baglanti=DBDataAccess.dbBaglanti(); 
			  Statement ifade=baglanti.createStatement(); 
			  
			  String insertSQL = "INSERT INTO departman (id, ad, odano) VALUES (13, 'IT', 1587)";

			  int etkilenenSatir1 = ifade.executeUpdate(insertSQL);

			  if (etkilenenSatir1 > 0) {
			      System.out.println("Eski tabloya (dbo.departman) veri başarıyla eklendi!");
			  }
			  
			  String selectSQL = "SELECT id, ad, odano FROM departman";
			  java.sql.ResultSet rs = ifade.executeQuery(selectSQL);
			  
			  System.out.println("--- Departman Listesi ---");

			 
			  while (rs.next()) {
			      int id = rs.getInt("id");
			      String ad = rs.getString("ad");
			      int odano = rs.getInt("odano");
			      
			      System.out.println("ID: " + id + " | Ad: " + ad + " | Oda No: " + odano);
			  }

			 
			  rs.close();
			  
			  ifade.close();
			  baglanti.close();
			  System.out.println("Bağlantı güvenli bir şekilde kapatıldı.");
			  
			 }
	

}

