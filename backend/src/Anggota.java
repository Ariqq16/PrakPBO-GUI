package Perpustakaan.backend.src;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Anggota {
     private int idanggota;
    private String nama;
    private String alamat;
    private String telepon;

    public Anggota() {}

    public Anggota(String nama, String alamat, String telepon) {
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
    }

    // Getter dan Setter
    public int getIdanggota() {
        return idanggota;
    }

    public void setIdanggota(int idanggota) {
        this.idanggota = idanggota;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    // Ambil 1 anggota berdasarkan id
    public Anggota getById(int id) {
        Anggota anggota = new Anggota();
        ResultSet rs = dbHelper.selectQuery("SELECT * FROM anggota WHERE idanggota = " + id);

        try {
            if (rs.next()) {
                anggota = new Anggota();
                anggota.setIdanggota(rs.getInt("idanggota"));
                anggota.setNama(rs.getString("nama"));
                anggota.setAlamat(rs.getString("alamat"));
                anggota.setTelepon(rs.getString("telepon"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return anggota;
    }

    // Ambil semua anggota
    public ArrayList<Anggota> getAll() {
        ArrayList<Anggota> listAnggota = new ArrayList<>();

        ResultSet rs = dbHelper.selectQuery("SELECT * FROM anggota");

        try {
            while (rs.next()) {
                Anggota anggota = new Anggota();
                anggota.setIdanggota(rs.getInt("idanggota"));
                anggota.setNama(rs.getString("nama"));
                anggota.setAlamat(rs.getString("alamat"));
                anggota.setTelepon(rs.getString("telepon"));

                listAnggota.add(anggota);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listAnggota;
    }

    // Search anggota
    public ArrayList<Anggota> search(String keyword) {
        ArrayList<Anggota> listAnggota = new ArrayList<>();

        String sql = "SELECT * FROM anggota WHERE "
                + "nama LIKE '%" + keyword + "%' OR "
                + "alamat LIKE '%" + keyword + "%' OR "
                + "telepon LIKE '%" + keyword + "%'";

        ResultSet rs = dbHelper.selectQuery(sql);

        try {
            while (rs.next()) {
                Anggota anggota = new Anggota();
                anggota.setIdanggota(rs.getInt("idanggota"));
                anggota.setNama(rs.getString("nama"));
                anggota.setAlamat(rs.getString("alamat"));
                anggota.setTelepon(rs.getString("telepon"));

                listAnggota.add(anggota);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listAnggota;
    }

    // Save (insert/update)
    public void save() {
        if (getIdanggota() == 0) {
            String sql = "INSERT INTO anggota (nama, alamat, telepon) VALUES ("
                    + "'" + nama + "', "
                    + "'" + alamat + "', "
                    + "'" + telepon + "')";
            this.idanggota = dbHelper.insertQueryGetId(sql);
        } else {
            String sql = "UPDATE anggota SET "
                    + "nama = '" + nama + "', "
                    + "alamat = '" + alamat + "', "
                    + "telepon = '" + telepon + "' "
                    + "WHERE idanggota = " + idanggota;
            dbHelper.executeQuery(sql);
        }
    }

    // Hapus
    public void delete() {
        String sql = "DELETE FROM anggota WHERE idanggota = " + idanggota;
        dbHelper.executeQuery(sql);
    }

    @Override
    public String toString() {
        return nama;
    }
}
