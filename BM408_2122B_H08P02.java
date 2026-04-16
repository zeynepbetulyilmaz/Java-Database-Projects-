 
package BM408_2122B_H08P02; 
 
import java.sql.*;



import java.io.*; 
 
public class BM408_2122B_H08P02 
{ 
 
 public static void main(String[] args)  
   throws ClassNotFoundException, SQLException, 
FileNotFoundException, UnsupportedEncodingException 
 { 
	 PrintWriter writer = new PrintWriter("C:\\Users\\www\\Desktop\\ivtu\\BM408_2122B_H08P01.txt", "UTF-8");
	 Connection baglanti = DBBaglanti.dbBaglanti();
	 
  Statement ifade=baglanti.createStatement(); 
  System.out.println("===Student Tablosu==="); 
  String SQLifade1="select * from Student where student_name like 'A%' AND schoolYear='Junior';"; 
  ResultSet sonucKumesi1=ifade.executeQuery(SQLifade1); 
  while(sonucKumesi1.next()) 
  { 
	  System.out.println(sonucKumesi1.getString(1) + " "
			    + sonucKumesi1.getString(2) + " "
			    + sonucKumesi1.getString(3) + " "
			    + sonucKumesi1.getString(4) + " "
			    + sonucKumesi1.getString(5) + " "
			    + sonucKumesi1.getString(6) + " "
			    + sonucKumesi1.getString(7));  
  
    
	  writer.println(sonucKumesi1.getString(1) + " "
			    + sonucKumesi1.getString(2) + " "
			    + sonucKumesi1.getString(3) + " "
			    + sonucKumesi1.getString(4) + " "
			    + sonucKumesi1.getString(5) + " "
			    + sonucKumesi1.getString(6) + " "
			    + sonucKumesi1.getString(7));
  } 
  writer.close();  
  System.out.println("============================"); 
 } 
} 