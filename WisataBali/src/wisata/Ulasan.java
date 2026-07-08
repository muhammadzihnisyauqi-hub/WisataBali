/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wisata;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Ulasan {

    private String idUlasan;
    private String namaPengunjung;
    private String komentar;

    private ArrayList<String> kodeUlasan;
    private ArrayList<String> dataPengunjung;
    private ArrayList<String> dataKomentar;

    public Ulasan() {

        this.kodeUlasan = new ArrayList<>();
        this.dataPengunjung = new ArrayList<>();
        this.dataKomentar = new ArrayList<>();

    }

    public Ulasan(String kode, String nama, String komentar) {

        this.idUlasan = kode;
        this.namaPengunjung = nama;
        this.komentar = komentar;

        this.kodeUlasan = new ArrayList<>();
        this.dataPengunjung = new ArrayList<>();
        this.dataKomentar = new ArrayList<>();

    }

    public int getIndexData(String kode) {

        int index = kodeUlasan.indexOf(kode);

        if (index < 0) {

            JOptionPane.showMessageDialog(null,
                    "Ulasan Tidak Ditemukan");

        }

        return index;

    }

    public void cariDataUlasan(String kode) {

        int index = getIndexData(kode);

        if (index >= 0) {

            String nama = dataPengunjung.get(index);
            String komen = dataKomentar.get(index);

            String pesan =
                    "ID Ulasan : " + kode
                    + "\nNama Pengunjung : " + nama
                    + "\nKomentar : " + komen;

            JOptionPane.showMessageDialog(null, pesan);

        } else {

            JOptionPane.showMessageDialog(null,
                    "Data Ulasan Kosong");

        }

    }

    public void inputKodeUlasan(String kode) {

        kodeUlasan.add(kode);

    }

    public void inputNamaPengunjung(String nama) {

        dataPengunjung.add(nama);

    }

    public void inputKomentar(String komentar) {

        dataKomentar.add(komentar);

    }

    public ArrayList<String> listKodeUlasan() {

        return kodeUlasan;

    }

    public ArrayList<String> listNamaPengunjung() {

        return dataPengunjung;

    }

    public ArrayList<String> listKomentar() {

        return dataKomentar;

    }

    public void editUlasan(int index,
            String kode,
            String nama,
            String komentar) {

        kodeUlasan.set(index, kode);
        dataPengunjung.set(index, nama);
        dataKomentar.set(index, komentar);

    }

    public void setIdUlasan(String id) {

        this.idUlasan = id;

    }

    public void setNamaPengunjung(String nama) {

        this.namaPengunjung = nama;

    }

    public void setKomentar(String komentar) {

        this.komentar = komentar;

    }

    public String getIdUlasan() {

        return idUlasan;

    }

    public String getNamaPengunjung() {

        return namaPengunjung;

    }

    public String getKomentar() {

        return komentar;

    }

}
