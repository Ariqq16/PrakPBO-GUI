package Perpustakaan.backend.src;
import java.util.ArrayList;
import java.sql.*;

public class Kategori {
    // 7. Tambahkan method getAll()
    public ArrayList<Kategori> getAll() {
        ArrayList<Kategori> ListKategori = new ArrayList<>();

        ResultSet rs = dbHelper.selectQuery("SELECT * FROM kategori");

        try {
            while (rs.next()) {
                Kategori kat = new Kategori();
                kat.setIdKategori(rs.getInt("idkategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));

                ListKategori.add(kat);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return ListKategori;
    }

    // 8. Tambahkan method search()
    public ArrayList<Kategori> search(String keyword) {
        ArrayList<Kategori> ListKategori = new ArrayList<>();
        String sql = "SELECT * FROM kategori WHERE "
                   + " nama LIKE '%" + keyword + "%' "
                   + " OR keterangan LIKE '%" + keyword + "%'";

        ResultSet rs = dbHelper.selectQuery(sql);

        try {
            while (rs.next()) {
                Kategori kat = new Kategori();
                kat.setIdKategori(rs.getInt("idkategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));

                ListKategori.add(kat);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return ListKategori;
    }

    // 9. Tambahkan method save()
    public void save() {
        if (getById(this.idKategori).getIdKategori() == 0) {
            // INSERT
            String SQL = "INSERT INTO kategori (nama, keterangan) VALUES("
                       + "'" + this.nama + "',"
                       + "'" + this.keterangan + "'"
                       + ")";
            
            // Dapatkan ID yang baru di-generate
            this.idKategori = dbHelper.insertQueryGetId(SQL);
        } else {
            // UPDATE
            String SQL = "UPDATE kategori SET "
                       + " nama = '" + this.nama + "', "
                       + " keterangan = '" + this.keterangan + "' "
                       + " WHERE idkategori = '" + this.idKategori + "'";
            
            dbHelper.executeQuery(SQL);
        }
    }

    // 10. Tambahkan method delete()
    public void delete() {
        String SQL = "DELETE FROM kategori WHERE idkategori = '" + this.idKategori + "'";
        dbHelper.executeQuery(SQL);
    }

    // 3. Tambahkan atribut sesuai field pada tabel kategori.
    private int idKategori;
    private String nama;
    private String keterangan;

    // 5. Tambahkan konstruktor default
    public Kategori() {
    }

    // 5. Tambahkan konstruktor custom
    public Kategori(String nama, String keterangan) {
        this.nama = nama;
        this.keterangan = keterangan;
    }

    // 4. Tambahkan getter dan setter (diasumsikan sudah dibuat)

    // Getter
    public int getIdKategori() {
        return idKategori;
    }

    public String getNama() {
        return nama;
    }

    public String getKeterangan() {
        return keterangan;
    }

    // Setter
    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // 6. Tambahkan method getById()
    public Kategori getById(int id) {
        Kategori kat = new Kategori(); 
        String query = "SELECT * FROM kategori " 
                     + " WHERE idKategori = '" + id + "'"; 
        
        ResultSet rs = dbHelper.selectQuery(query);
        
        try {
            while (rs.next()) {
                kat = new Kategori(); 
                
                kat.setIdKategori(rs.getInt("idKategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));
            }
        } catch (Exception e) {
            e.printStackTrace();
           
        }
        
            return kat;
        }
    }