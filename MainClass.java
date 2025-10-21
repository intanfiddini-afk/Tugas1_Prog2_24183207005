/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
public class MainClass {
    public static void main(String[] args) {
        Hewan hewan1 = new Hewan("Kiki", "Kucing", 3);
        Hewan hewan2 = new Hewan("Boni", "Anjing", 5);

        System.out.println("Data Hewan Pertama:");
        hewan1.tampilkanData();

        System.out.println("Data Hewan Kedua:");
        hewan2.tampilkanData();
    }
}

