package com.mycompany.tugas01;
import com.mycompany.tugas01.akademis.MataKuliah;


public class Main {
    public static void main(String[] args) {
      Mahasiswa mhs = new Mahasiswa();
      MataKuliah mk = new MataKuliah();
      mk.kodeMk = "TI001";
      mk.namaMk = "Pemrograman Java"; 
        System.out.println("NPM           :" + mhs.npm);
        System.out.println("Nama          :" + mhs.nama);
        System.out.println("Semester      :"+ mhs.semester);
        System.out.println("IPK           :" + mhs.IPK);
        System.out.println("NamaMK        :" + mk.namaMk);
    }
    
    public static class Mahasiswa{
        String npm = "2410010454";
        String nama = "Muhammad Dzakwan Najmi";
        int semester = 4;
        double IPK = 3.9;
    }
    
    
}
