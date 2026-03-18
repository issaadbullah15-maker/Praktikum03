package Perpustakaan;

public class MainPerpustakaan {

    public static void main(String[] args) {

        Perpustakaan perpus = new Perpustakaan("Perpustakaan SaMec");

        String[] kategori = {
        "Teknologi","Filsafat","Sejarah",
        "Agama","Psikologi","Politik","Fiksi"
        };

        String sinopsis =
        "Buku ini membahas berbagai konsep penting yang membantu pembaca memahami topik";

        for(String namaKategori : kategori){

            Kategori k = new Kategori(namaKategori);

            for(int i=1;i<=5;i++){

                Buku b = new Buku(namaKategori + " Buku " + i, sinopsis);

                b.tambahPenulis("Penulis " + i);

                k.tambahBuku(b);
            }

            perpus.tambahKategori(k);
        }

        perpus.tampilkanPerpustakaan();

        Buku test = new Buku(
        "Belajar Java",
        "Buku ini menjelaskan konsep dasar pemrograman java untuk pemula"
        );

        test.tambahPenulis("Andi");

        System.out.println("\nRoyalti 10% : " + test.hitungRoyalti(100000));
        System.out.println("Royalti 20% : " + test.hitungRoyalti(100000,20));

        test.simpanFile("dataBuku.txt");

    }
}