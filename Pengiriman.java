/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg230_kuis_pbo_e;

/**
 *
 * @author Lab Informatika
 */
public abstract class Pengiriman {
    private String resi;
    private Alamat alamat;
    protected double beratPaket;
    
    public Pengiriman(String resi, Alamat alamat, double beratPaket)
     throws DataTidakValidException {   
        if (beratPaket <= 0){
            throw new DataTidakValidException("[DITOLAK] Berat paket harus lebih dari 0.");
        }
        if (!resi.startsWith("EXP")){
            throw new DataTidakValidException("[DITOLAK] Kode pengiriman wajib diawali 'EXP'.");
        }
        this.resi = resi;
        this.alamat = alamat;
        this.beratPaket = beratPaket;
    }
    public abstract double hitungHarga();
    
    public String getResi(){
        return resi;
    }
    public Alamat getAlamat(){
        return alamat;
    }
}

