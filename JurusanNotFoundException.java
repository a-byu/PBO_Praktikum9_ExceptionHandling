/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tap9sisteminputdatamahasiswa;

/**
 *
 * @author wajdie
 */
public class JurusanNotFoundException extends DataMahasiswaException{
    private final String jurusan;
    
    public JurusanNotFoundException(String pesan, String jurusan) {
        super(pesan);
        this.jurusan = jurusan;
    }
    
    public String getJurusan() { return jurusan; }
}
