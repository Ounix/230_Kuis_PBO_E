/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg230_kuis_pbo_e;

/**
 *
 * @author Lab Informatika
 */

import com.sun.source.tree.ContinueTree;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TerminalKasir {
    public static void main(String[] args){
      Scanner scanner = new Scanner (System.in);  
      
    Pengiriman[] daftarPengiriman = new Pengiriman[100];
    int jumlahPengiriman = 0;
    boolean lanjut = true;
    
    System.out.println("=== Terminal Kasir ===");
    
    while (lanjut && jumlahPengiriman < 100){
            System.out.println("\nInput Resi " + (jumlahPengiriman + 1));
            try {
                System.out.print("Kode Pengiriman (Awali 'EXP')\t:");
                String resi = scanner.nextLine();
                System.out.print("Jalan \t:");
                String jalan = scanner.nextLine();
                System.out.print("Kota \t:");
                String kota = scanner.nextLine();
                System.out.print("Kode Pos \t:");
                String kode = scanner.nextLine();
                
                System.out.println("Harga Dasar (Rp)\t\t: ");
                double hargaDasar = scanner.nextDouble();
                
                System.out.println("Layanan (1. Reguler, 2. VIP, 3. Instan)\t: ");
                int kelas = scanner.nextLine();
                scanner.nextLine();
                
                Alamat alamat = new Alamat (jalan, kota, kode);
                Pengiriman pengirimanBaru = null;
                
                switch (kelas){
                    case 1:
                        pengirimanBaru = new LayananReguler (resi, alama, beratPaket);
                        break;
                    case 2: 
                        pengirimanBaru = new LayananVip (resi, alama, beratPaket);
                        break;
                    case 3: 
                        pengirimanBaru = new LayananInstan (resi, alama, beratPaket);
                        break;
                    default:
                        System.out.println("[DITOLAK] Layanan tidak valid.");
                        continue;
                }
                daftarPengiriman [jumlahPengiriman] = pengirimanBaru;
                jumlahPengiriman++;
                System.out.println("[INFO] Layanan berhasil diterbitkan.");
                
            } catch (DataTidakValidException e) {
                System.out.println(e.getMessage());
            } catch (InputMismatchException e){
                System.out.println("[ERROR SISTEM] Input harga/ layanan harus berupa angka!");
                scanner.nextLine();
            }  
            System.out.println("Cetak tiket lain? (y/n): ");
            String jawab = scanner.nextLine();
            if (!jawab.equalsIgnoreCase("y")){
                lanjut = false;
            }
        }  
        System.out.println("\nREKAPITULASI PENGIRIMAN");
        if (jumlahPengiriman == 0){
            System.out.println("Belum ada pengiriman yang diterbitkan.");
        } else {
            for (int i = 0; i < jumlahPengiriman; i++){
                Pengiriman t = daftarPengiriman[i];
                
                System.out.println("Nomor Resi: " + t.getResi());
                System.out.println("Nomor Alamat: " + t.getinfoAlamat());
                System.out.println("Total Harga : Rp " + t.hitungHarga());
                
                if(t instanceof LayananPremium){
                    System.out.println("Fasilitas : " + ((LayananPremium)t).getLayananPrioritas());
                }
                System.out.println("----------------------");
            }    
        }
        System.out.println("Sesi loket diakhiri.");
        scanner.close();
    }
}

