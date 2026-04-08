package com.mycompany.tugas01;
import com.mycompany.tugas01.akademis.MataKuliah;


public class Main {

    public static void main(String[] args) {
      Mahasiswa mhs = new Mahasiswa();
        System.out.println("NPM        :" + mhs.npm);
        System.out.println("Nama       :" + mhs.nama);
        System.out.println("Semester   :"+ mhs.semester);
        System.out.println("IPK        :" + mhs.IPK);
        System.out.println("Mata Kuliah:" + MataKuliah.namaMk);
        System.out.println("Kode Mk    :" + MataKuliah.kodeMk);
    }
    
    public static class Mahasiswa{
        String npm = "2410010454";
        String nama = "Muhammad Dzakwan Najmi";
        int semester = 4;
        double IPK = 3.9;
    }
}
