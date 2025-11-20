package Perpustakaan.frontend;
import Perpustakaan.backend.*;
import Perpustakaan.backend.src.Kategori;
public class TestBackEnd {
	public static void main(String[] args) {
        // Inisialisasi objek Kategori
        Kategori kat1 = new Kategori("Novel", "Koleksi buku novel");
        Kategori kat2 = new Kategori("Referensi", "Buku referensi ilmiah");
        Kategori kat3 = new Kategori("Komik", "Komik anak-anak");
        
        // test insert
        kat1.save();
        kat2.save();
        kat3.save();
        
        // test update
        // Mengubah keterangan kat2
        kat2.setKeterangan("Koleksi buku referensi ilmiah");
        kat2.save();
        
        // test delete
        // Menghapus kat3
        kat3.delete();
        
        // test select all
        System.out.println("// Test Select All");
        for (Kategori k : new Kategori().getAll())
        {
            System.out.println("Nama: " + k.getNama() + ", Ket: " + k.getKeterangan());
        }
        
        System.out.println("\n// Test Search");
        // test search
        for (Kategori k : new Kategori().search("ilmiah"))
        {
            System.out.println("Nama: " + k.getNama() + ", Ket: " + k.getKeterangan());
        }
    }
    }

