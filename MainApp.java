package com.proje.main;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        // Sorgularımızın olduğu sınıftan bir nesne üretiyoruz
        SorguYonetici yonetici = new SorguYonetici();
        Scanner scanner = new Scanner(System.in);

        int secim = -1;
        
        System.out.println("=== VERİTABANI YÖNETİM SİSTEMİ ===");
        
        while (secim != 0) {
        	
        	System.out.println(); // Araya bir satır boşluk bırakır
            System.out.println("--------------------------------------------------");
        	
        System.out.println("1 - Sipariş Detaylarını Listele (Sorgu 08-09)");
        System.out.println("2 - Müşteri Toplam Harcamalarını Hesapla (Sorgu 10)");
        System.out.println("3 - Personel Oda Numaralarını Listele (Sorgu 11)");
        System.out.println("4 - Firma Adreslerini Listele (Sorgu 12)");
        System.out.println("5 - Teslim Edilen Ürünleri Listele (Sorgu 13)");
        System.out.println("6 - Ürün Grubuna Göre Siparişleri Listele (Sorgu 14)");
        System.out.println("0 - Çıkış Yap");
        System.out.print("Lütfen çalıştırmak istediğiniz sorguyu seçin: ");

        secim = scanner.nextInt();

        switch (secim) {
            case 1:
                yonetici.siparisDetaylariSorgu09();
                break;
            case 2:
                yonetici.musteriToplamTutarSorgu10();
                break;
            case 3:
            	yonetici.personelOdaSorgu11();
                break;
            case 4:
                yonetici.firmaAdresSorgu12();
                break;
            case 5:
                yonetici.teslimEdilenUrunlerSorgu13();
                break;
            case 6:
                yonetici.urunGrubuSiparisSorgu14();
                break;
            case 0:
            	System.out.println("Program kapatılıyor...");
            	break;
            default:
                System.out.println("Hatalı seçim yaptınız! Lütfen menüdeki numaralardan birini girin.");
        }
        
        }


        scanner.close();
    }
}