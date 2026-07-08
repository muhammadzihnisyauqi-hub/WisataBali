/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wisata;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author LOQ
 */
public class Wisata {
    // ATRIBUT
    private String idWisata;
    private String namaWisata;
    private String lokasi;
    
    // ARRAYLIST
    private ArrayList<String> dataWisata;
    private ArrayList<String> kodeWisata;
    private ArrayList<String> lokasiWisata;
    
    // KONSTRUKTOR KOSONG
    public Wisata(){

        this.dataWisata = new ArrayList<>();
        this.kodeWisata = new ArrayList<>();
        this.lokasiWisata = new ArrayList<>();

    }
    
    // KONSTRUKTOR ISI
    public Wisata(String kode,String nama,String lokasi){

        this.idWisata = kode;
        this.namaWisata = nama;
        this.lokasi = lokasi;

        this.dataWisata = new ArrayList<>();
        this.kodeWisata = new ArrayList<>();
        this.lokasiWisata = new ArrayList<>();

    }
    
    // CARI INDEX
    public int getIndexData(String kodeWisata){

        int index = this.kodeWisata.indexOf(kodeWisata);

        if(index<0){

            JOptionPane.showMessageDialog(null,
                    "Data Wisata Tidak Ditemukan");

        }

        return index;

    }
    
    // CARI DATA
    public void cariDataWisata(String kode){

        int index = getIndexData(kode);

        if(index>=0){

            String nama = this.dataWisata.get(index);
            String lokasi = this.lokasiWisata.get(index);

            String pesan =
                    "ID Wisata : "+kode+
                    "\nNama Wisata : "+nama+
                    "\nLokasi : "+lokasi;

            JOptionPane.showMessageDialog(null,pesan);

        }else{

            JOptionPane.showMessageDialog(null,
                    "Data Wisata Kosong");

        }

    }
    
    // INPUT DATA
    public void inputKodeWisata(String kode){

        this.kodeWisata.add(kode);

    }

    public void inputNamaWisata(String nama){

        this.dataWisata.add(nama);

    }

    public void inputLokasiWisata(String lokasi){

        this.lokasiWisata.add(lokasi);

    }

    // LIST DATA
    public ArrayList<String> listDataKodeWisata(){

        return this.kodeWisata;

    }

    public ArrayList<String> listDataNamaWisata(){

        return this.dataWisata;

    }

    public ArrayList<String> listLokasiWisata(){

        return this.lokasiWisata;

    }

    // EDIT
    public void editWisata(int index,
            String id,
            String nama,
            String lokasi){

        kodeWisata.set(index,id);
        dataWisata.set(index,nama);
        lokasiWisata.set(index,lokasi);

    }
    
    // HAPUS DATA
    public void hapusWisata(int index){

        kodeWisata.remove(index);

        dataWisata.remove(index);

        lokasiWisata.remove(index);

    }

    // SETTER
    public void setIdWisata(String id){

        this.idWisata=id;

    }

    public void setNamaWisata(String nama){

        this.namaWisata=nama;

    }

    public void setLokasi(String lokasi){

        this.lokasi=lokasi;

    }

    // GETTER
    public String getIdWisata(){

        return this.idWisata;

    }

    public String getNamaWisata(){

        return this.namaWisata;

    }

    public String getLokasi(){

        return this.lokasi;

    }
}
