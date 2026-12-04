/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tap9sisteminputdatamahasiswa;

/**
 *
 * @author wajdie
 */
public class UsiaTidakValidException extends DataMahasiswaException{
    private final int usia;
    
    public UsiaTidakValidException(String pesan, int usia) {
        super(pesan);
        this.usia = usia;
    }
    
    public int getUsia() { return usia; }
}
