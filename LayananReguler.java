/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg230_kuis_pbo_e;

/**
 *
 * @author Lab Informatika
 */
public class LayananReguler extends Pengiriman{
    public LayananReguler(String resi, Alamat alamat, double beratPaket)throws DataTidakValidException{
        super(resi, alamat, beratPaket);
    }
    @Override
    public double hitungHarga(){
      return beratPaket * 10000;   
    }    
}
