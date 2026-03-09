/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pendataan_Penonton_Bioskop;

/**
 *
 * @author HARIS
 */
public class PenontonBioskop {
    String idPenonton;
    String namaPenonton;
    String judulFilm;
    String nomorKursi;
    int usia;

    public void setDataString(String idPenonton, String namaPenonton, String judulFilm, String nomorKursi) {
        this.idPenonton = idPenonton;
        this.namaPenonton = namaPenonton;
        this.judulFilm = judulFilm;
        this.nomorKursi = nomorKursi;
    }

    public void setDataInt(int usia) {
        this.usia = usia;
    }

    public void tampilkanTiket() {
        System.out.println("ID Penonton    : " + idPenonton);
        System.out.println("Nama Penonton  : " + namaPenonton);
        System.out.println("Judul Film     : " + judulFilm);
        System.out.println("Nomor Kursi    : " + nomorKursi);
        System.out.println("Usia           : " + usia + " Tahun");
    }
}
