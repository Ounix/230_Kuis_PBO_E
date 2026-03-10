/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg230_kuis_pbo_e;

/**
 *
 * @author Lab Informatika
 */
public class LayananVip extends Pengiriman implements LayananPremium{
    public LayananVip(String resi, Alamat alamat, double beratPaket) throws  DataTidakValidException{
        super(resi, alamat, beratPaket);
    }
    
    @Override
    public double hitungHarga(){
        return beratPaket * 20000;
    }
    
    @Override
    public String getLayananPrioritas(){
        return "3 Hari Sampai";
    }
}
