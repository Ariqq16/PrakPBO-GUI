import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class FrmAnggota extends javax.swing.JFrame {

    public FrmAnggota() {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    public void kosongkanForm() {
        txtId.setText("0");
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");
    }

    public void tampilkanData() {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        ArrayList<Anggota> list = new Anggota().getAll();
        Object row[] = new Object[4];

        tblAnggota.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (Anggota a : list) {
            row[0] = a.getIdanggota();
            row[1] = a.getNama();
            row[2] = a.getAlamat();
            row[3] = a.getTelepon();

            ((DefaultTableModel) tblAnggota.getModel()).addRow(row);
        }
    }

    public void cari(String keyword) {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        ArrayList<Anggota> list = new Anggota().search(keyword);
        Object row[] = new Object[4];

        tblAnggota.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for (Anggota a : list) {
            row[0] = a.getIdanggota();
            row[1] = a.getNama();
            row[2] = a.getAlamat();
            row[3] = a.getTelepon();

            ((DefaultTableModel) tblAnggota.getModel()).addRow(row);
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        lblId = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        lblAlamat = new javax.swing.JLabel();
        lblTelepon = new javax.swing.JLabel();

        txtId = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField();
        txtAlamat = new javax.swing.JTextField();
        txtTelepon = new javax.swing.JTextField();

        btnSimpan = new javax.swing.JButton();
        btnTambahBaru = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();

        jScrollPane1 = new javax.swing.JScrollPane();
        tblAnggota = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblId.setText("ID Anggota");
        lblNama.setText("Nama");
        lblAlamat.setText("Alamat");
        lblTelepon.setText("Telepon");

        txtId.setEnabled(false);

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(evt -> btnSimpanActionPerformed(evt));

        btnTambahBaru.setText("Tambah Baru");
        btnTambahBaru.addActionListener(evt -> kosongkanForm());

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(evt -> btnHapusActionPerformed(evt));

        btnCari.setText("Cari");
        btnCari.addActionListener(evt -> cari(txtCari.getText()));

        tblAnggota.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "Nama", "Alamat", "Telepon"}
        ));
        tblAnggota.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAnggotaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblAnggota);

        // Layout bisa Anda generate otomatis di NetBeans
        // (kode layout panjang, jadi dibiarkan default)
        pack();
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        Anggota a = new Anggota();
        a.setIdanggota(Integer.parseInt(txtId.getText()));
        a.setNama(txtNama.getText());
        a.setAlamat(txtAlamat.getText());
        a.setTelepon(txtTelepon.getText());
        a.save();

        txtId.setText("" + a.getIdanggota());
        tampilkanData();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblAnggota.getSelectedRow();
        int id = Integer.parseInt(tblAnggota.getValueAt(row, 0).toString());

        Anggota a = new Anggota().getById(id);
        a.delete();
        kosongkanForm();
        tampilkanData();
    }

    private void tblAnggotaMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblAnggota.getSelectedRow();

        txtId.setText(tblAnggota.getValueAt(row, 0).toString());
        txtNama.setText(tblAnggota.getValueAt(row, 1).toString());
        txtAlamat.setText(tblAnggota.getValueAt(row, 2).toString());
        txtTelepon.setText(tblAnggota.getValueAt(row, 3).toString());
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FrmAnggota().setVisible(true));
    }

    // Variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambahBaru;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblAlamat;
    private javax.swing.JLabel lblTelepon;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblAnggota;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtTelepon;

    public static class Anggota {
        private int idanggota;
        private String nama;
        private String alamat;
        private String telepon;

        private static ArrayList<Anggota> records = new ArrayList<>();
        private static int idCounter = 1;

        public Anggota() {
        }

        public int getIdanggota() { return idanggota; }
        public void setIdanggota(int idanggota) { this.idanggota = idanggota; }

        public String getNama() { return nama; }
        public void setNama(String nama) { this.nama = nama; }

        public String getAlamat() { return alamat; }
        public void setAlamat(String alamat) { this.alamat = alamat; }

        public String getTelepon() { return telepon; }
        public void setTelepon(String telepon) { this.telepon = telepon; }

        public ArrayList<Anggota> getAll() {
            return new ArrayList<>(records);
        }

        public ArrayList<Anggota> search(String keyword) {
            ArrayList<Anggota> result = new ArrayList<>();
            String k = (keyword == null) ? "" : keyword.toLowerCase();
            for (Anggota a : records) {
                boolean matches = (a.getNama() != null && a.getNama().toLowerCase().contains(k))
                    || (a.getAlamat() != null && a.getAlamat().toLowerCase().contains(k))
                    || (a.getTelepon() != null && a.getTelepon().toLowerCase().contains(k));
                if (matches) {
                    result.add(a);
                }
            }
            return result;
        }

        public Anggota getById(int id) {
            for (Anggota a : records) {
                if (a.getIdanggota() == id) return a;
            }
            return null;
        }

        public void save() {
            if (this.idanggota == 0) {
                this.idanggota = idCounter++;
                records.add(this);
            } else {
                for (int i = 0; i < records.size(); i++) {
                    if (records.get(i).getIdanggota() == this.idanggota) {
                        records.set(i, this);
                        return;
                    }
                }
                records.add(this);
            }
        }

        public void delete() {
            records.removeIf(a -> a.getIdanggota() == this.idanggota);
        }
    }
}