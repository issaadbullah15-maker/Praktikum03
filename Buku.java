package Perpustakaan;

import java.io.*;
import java.util.ArrayList;

public class Buku {

    String judul;
    ArrayList<String> penulis;
    String sinopsis;

    public Buku(String judul, String sinopsis) {
        this.judul = judul;
        this.sinopsis = sinopsis;
        penulis = new ArrayList<>();
    }

    public void tambahPenulis(String namaPenulis) {
        penulis.add(namaPenulis);
    }

    public void tampilkanBuku() {
        System.out.println("Judul Buku : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.println("Sinopsis : " + sinopsis);
        System.out.println("Jumlah kata sinopsis : " + hitungJumlahKata());
    }

    public int hitungJumlahKata() {
        String[] kata = sinopsis.split(" ");
        return kata.length;
    }

    public int cekKesamaan(Buku bukuLain) {

        int sama = 0;
        int total = 3;

        if(this.judul.equals(bukuLain.judul)){
            sama++;
        }

        if(this.sinopsis.equals(bukuLain.sinopsis)){
            sama++;
        }

        if(this.penulis.equals(bukuLain.penulis)){
            sama++;
        }

        return (sama * 100) / total;
    }

    public Buku copy(){
        Buku bukuBaru = new Buku(this.judul, this.sinopsis);
        bukuBaru.penulis = new ArrayList<>(this.penulis);
        return bukuBaru;
    }

    public void bacaFile(String pathFile){
        try{
            BufferedReader br = new BufferedReader(new FileReader(pathFile));

            this.judul = br.readLine();
            String penulisFile = br.readLine();
            this.sinopsis = br.readLine();

            penulis.clear();
            penulis.add(penulisFile);

            br.close();

        }catch(Exception e){
            System.out.println("Terjadi kesalahan membaca file");
        }
    }

    public void simpanFile(String namaFile){
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile));

            bw.write(judul);
            bw.newLine();

            for(String p : penulis){
                bw.write(p);
                bw.newLine();
            }

            bw.write(sinopsis);

            bw.close();

        }catch(Exception e){
            System.out.println("Terjadi kesalahan menyimpan file");
        }
    }

    public double hitungRoyalti(double harga){
        return harga * 0.10;
    }

    public double hitungRoyalti(double harga, double persen){
        return harga * persen / 100;
    }

}