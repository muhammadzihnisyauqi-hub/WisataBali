/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wisata;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Fasilitas {

    private String idFasilitas;
    private String namaFasilitas;
    private String keterangan;

    private ArrayList<String> kodeFasilitas;
    private ArrayList<String> dataFasilitas;
    private ArrayList<String> dataKeterangan;

    public Fasilitas() {

        this.kodeFasilitas = new ArrayList<>();
        this.dataFasilitas = new ArrayList<>();
        this.dataKeterangan = new ArrayList<>();

    }

    public Fasilitas(String kode, String nama, String ket) {

        this.idFasilitas = kode;
        this.namaFasilitas = nama;
        this.keterangan = ket;

        this.kodeFasilitas = new ArrayList<>();
        this.dataFasilitas = new ArrayList<>();
        this.dataKeterangan = new ArrayList<>();

    }

    public int getIndexData(String kode) {

        int index = this.kodeFasilitas.indexOf(kode);

        if (index < 0) {

            JOptionPane.showMessageDialog(null,
                    "Fasilitas Tidak Ditemukan");

        }

        return index;

    }

    public void cariDataFasilitas(String kode) {

        int index = getIndexData(kode);

        if (index >= 0) {

            String nama = dataFasilitas.get(index);
            String ket = dataKeterangan.get(index);

            String pesan =
                    "ID Fasilitas : " + kode
                    + "\nNama Fasilitas : " + nama
                    + "\nKeterangan : " + ket;

            JOptionPane.showMessageDialog(null, pesan);

        } else {

            JOptionPane.showMessageDialog(null,
                    "Data Fasilitas Kosong");

        }

    }

    public void inputKodeFasilitas(String kode) {

        this.kodeFasilitas.add(kode);

    }

    public void inputNamaFasilitas(String nama) {

        this.dataFasilitas.add(nama);

    }

    public void inputKeterangan(String ket) {

        this.dataKeterangan.add(ket);

    }

    public ArrayList<String> listKodeFasilitas() {

        return this.kodeFasilitas;

    }

    public ArrayList<String> listNamaFasilitas() {

        return this.dataFasilitas;

    }

    public ArrayList<String> listKeterangan() {

        return this.dataKeterangan;

    }

    public void editFasilitas(int index,
            String kode,
            String nama,
            String ket) {

        kodeFasilitas.set(index, kode);
        dataFasilitas.set(index, nama);
        dataKeterangan.set(index, ket);

    }
    
    public void hapusFasilitas(int index){

        kodeFasilitas.remove(index);

        dataFasilitas.remove(index);

        dataKeterangan.remove(index);

    }

    public void setIdFasilitas(String id) {

        this.idFasilitas = id;

    }

    public void setNamaFasilitas(String nama) {

        this.namaFasilitas = nama;

    }

    public void setKeterangan(String ket) {

        this.keterangan = ket;

    }

    public String getIdFasilitas() {

        return this.idFasilitas;

    }

    public String getNamaFasilitas() {

        return this.namaFasilitas;

    }

    public String getKeterangan() {

        return this.keterangan;

    }

}
