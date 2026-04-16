package bm6049H6P01;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement; 

public class BM6049H6P01 {

	public static void main(String[] args)throws ClassNotFoundException, SQLException, FileNotFoundException, UnsupportedEncodingException
	{ 
		
		String masaustuYolu = System.getProperty("user.home") + "\\Desktop\\ivtu\\";
		PrintWriter writer = new PrintWriter(masaustuYolu + "BM408OutFile05.txt", "UTF-8");
		  Connection baglanti=DBDataAccess.dbBaglanti(); 
		  Statement ifade=baglanti.createStatement(); 
		  System.out.println("===BM408Departman Tablosu==="); 
		  String SQLifade1="Select * from BM408Departman"; 
		  ResultSet sonucKumesi1=ifade.executeQuery(SQLifade1); 
		  while(sonucKumesi1.next()) 
		  { 
		   System.out.println(sonucKumesi1.getString(1) 
		     +"   "+sonucKumesi1.getString(2) 
		   +"   "+sonucKumesi1.getString(3)); 
		   writer.println(sonucKumesi1.getString(1) 
		     +"   "+sonucKumesi1.getString(2) 
		   +"   "+sonucKumesi1.getString(3)); 
		  } 
		  writer.close();   
		  System.out.println("============================"); 
		 }
	}
