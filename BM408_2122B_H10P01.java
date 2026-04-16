package BM408_2122B_H10P01; 
import java.sql.*;


import java.io.*; 
public class BM408_2122B_H10P01 
{ 
public static void main(String[] args) 
throws ClassNotFoundException, SQLException, 
FileNotFoundException, UnsupportedEncodingException 
{ 
	PrintWriter writer1 = new PrintWriter("C:\\Users\\www\\Desktop\\ivtu\\BM408_2122B_H08P01.txt", "UTF-8");
	 Connection baglanti1 = dbBaglanti.DBBaglanti(); 
	 
  Statement ifade1=baglanti1.createStatement(); 
  System.out.println("===Student Tablosu==="); 
  System.out.println("Student Tablosundaki Kayıt Sayısı"); 
  String SQLifade1="select count (*) as kayitsayisi from Student;"; 
  ResultSet sonucKumesi1=ifade1.executeQuery(SQLifade1); 
     
  while(sonucKumesi1.next()) 
  { 
   System.out.println(sonucKumesi1.getString(1));  
  
   writer1.println(sonucKumesi1.getString(1)); 
  } 
   
  writer1.close();  
  System.out.println("============================"); 
   
  PrintWriter writer2 = new PrintWriter("C:\\Users\\www\\Desktop\\ivtu\\BM408_2122B_H08P01.txt", "UTF-8");
	 Connection baglanti2 = dbBaglanti.DBBaglanti(); 
 

     Statement ifade2=baglanti2.createStatement(); 
     System.out.println("===Student Tablosu==="); 
     System.out.println("Student Tablosundaki Öğrencilerin GPA Ortalaması"); 
     String SQLifade2="select avg(gpa) as gpaortalamasi from Student;"; 
     ResultSet sonucKumesi2=ifade2.executeQuery(SQLifade2); 
  
     while(sonucKumesi2.next()) 
     { 
      System.out.println(sonucKumesi2.getString(1));    
      writer2.println(sonucKumesi2.getString(1)); 
  }   
  
     while(sonucKumesi2.next()) 
     { 
      System.out.println(sonucKumesi2.getString(1));    
      writer2.println(sonucKumesi2.getString(1)); 
     } 
      
     writer2.close();  
     System.out.println("============================"); 
 } 
} 