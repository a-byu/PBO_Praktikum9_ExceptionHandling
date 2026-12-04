/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tap9sisteminputdatamahasiswa;

/**
 *
 * @author wajdie
 */
import java.util.Scanner;

public class MainInputMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ValidatorMahasiswa validator = new ValidatorMahasiswa();
        boolean valid = false;
        
        while (!valid) {
            System.out.println("\n=== INPUT DATA MAHASISWA ===");
            
            try {
                System.out.println("masukkan NIM (10 digit): ");
                String nim = sc.nextLine().trim();
                
                System.out.println();
                System.out.println("Masukkan Nama: ");
                String nama = sc.nextLine().trim();
                
                System.out.println();
                System.out.println("Masukkan Usia: ");
                int usia = Integer.parseInt(sc.nextLine());
                
                System.out.println();
                System.out.println("Masukkan Jurusan: ");
                String jurusan = sc.nextLine().trim().toUpperCase();
                
                Mahasiswa mhs = new Mahasiswa(nim, nama, usia, jurusan);
                validator.validasi(mhs);

                valid = true;
                System.out.println("\n=== DATA MAHASISWA BERHASIL DISIMPAN ===");
                System.out.println("NIM     : " + mhs.getNim());
                System.out.println("Nama    : " + mhs.getNama());
                System.out.println("Usia    : " + mhs.getUsia());
                System.out.println("Jurusan : " + mhs.getJurusan());
                
            } catch (NIMFormatException e) {
                System.out.println("Error NIM: " + e.getMessage());
            } catch (UsiaTidakValidException e) {
                System.out.println("Error Usia: " + e.getMessage());
            } catch (JurusanNotFoundException e) {
                System.out.println("Error Jurusan: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error Input: Usia harus berupa angka!");
            }
        }
    }
}
