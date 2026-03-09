/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pendataan_Penonton_Bioskop;

/**
 *
 * @author HARIS
 */
public class MainBioskop {
    public static void Main(String[] args) {
        PenontonBioskop p1 = new PenontonBioskop();

        p1.setDataString("TIX-001", "Hariz Aswar Annas", "Fast & Furious", "A-12");
        p1.setDataInt(20);

        System.out.println("========== TIKET BIOSKOP ==========");
        p1.tampilkanTiket();
        System.out.println("===================================");
    }
}