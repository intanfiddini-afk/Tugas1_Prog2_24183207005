/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
public class Hewan {
    String nama;
    String jenis;
    int umur;

    public Hewan(String nama, String jenis, int umur) {
        this.nama = nama;
        this.jenis = jenis;
        this.umur = umur;
    }

    public void tampilkanData() {
        System.out.println("Nama Hewan  : " + nama);
        System.out.println("Jenis Hewan : " + jenis);
        System.out.println("Umur Hewan  : " + umur + " tahun");
        System.out.println("---------------------------------");
    }
}


