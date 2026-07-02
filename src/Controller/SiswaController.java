/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author anandaanugrah
 */
import Koneksi.KoneksiDatabase;
import Model.SiswaModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class SiswaController {

    Connection conn = KoneksiDatabase.getConnection();
    
    public void simpan(SiswaModel siswa) {

        try {

            String sql = "INSERT INTO siswa VALUES(?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, siswa.getNis());
            ps.setString(2, siswa.getNama());
            ps.setString(3, siswa.getEmail());
            ps.setString(4, siswa.getNoHp());
            ps.setString(5, siswa.getJurusan());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Data berhasil disimpan");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());

        }

    }
    
    public SiswaModel cari(String nis) {

        SiswaModel siswa = null;

        try {

            String sql = "SELECT * FROM siswa WHERE nis=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nis);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                siswa = new SiswaModel();

                siswa.setNis(rs.getString("nis"));
                siswa.setNama(rs.getString("nama"));
                siswa.setEmail(rs.getString("email"));
                siswa.setNoHp(rs.getString("no_hp"));
                siswa.setJurusan(rs.getString("jurusan"));

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());

        }

        return siswa;

    }
    
    public void edit(SiswaModel siswa) {

        try {

            String sql = "UPDATE siswa SET nama=?,email=?,no_hp=?,jurusan=? WHERE nis=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, siswa.getNama());
            ps.setString(2, siswa.getEmail());
            ps.setString(3, siswa.getNoHp());
            ps.setString(4, siswa.getJurusan());
            ps.setString(5, siswa.getNis());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Data berhasil diubah");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());

        }

    }
    
    public void hapus(String nis) {

        try {

            String sql = "DELETE FROM siswa WHERE nis=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nis);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Data berhasil dihapus");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());

        }

    }

}
