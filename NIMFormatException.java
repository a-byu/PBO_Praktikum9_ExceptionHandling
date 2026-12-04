/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tap9sisteminputdatamahasiswa;

/**
 *
 * @author wajdie
 */
public class NIMFormatException extends DataMahasiswaException{
    private final String nim;
    
    public NIMFormatException(String pesan, String nim) {
        super(pesan);
        this.nim = nim;
    }
    
    public String getNim() { return nim; }
}