/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tap9sisteminputdatamahasiswa;

/**
 *
 * @author wajdie
 */
import java.util.ArrayList;

public class ValidatorMahasiswa {
    
    public void validasi(Mahasiswa m) throws NIMFormatException, UsiaTidakValidException, JurusanNotFoundException {
        
        String nim = m.getNim();
        int usia = m.getUsia();
        String jurusan = m.getJurusan().trim().toUpperCase();
        
        ArrayList<String> daftarJurusan = new ArrayList<>();
        daftarJurusan.add("SI");
        daftarJurusan.add("TI");
        daftarJurusan.add("SK");
        daftarJurusan.add("MI");
        daftarJurusan.add("KA");
                      
        if (!nim.matches("\\d{10}")) {
            throw new NIMFormatException("NIM harus 10 digit!", nim);
        }
        if (usia < 17) {
            throw new UsiaTidakValidException("Usia minimal 17 tahun.", usia);
        }
        if (usia > 40) {
            throw new UsiaTidakValidException("Usia maksimal 40 tahun.", usia);
        }
        if (!daftarJurusan.contains(jurusan)) {
            throw new JurusanNotFoundException("Jurusan tidak ditemukan.", jurusan);
        }
    }
}