/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Koneksi;

/**
 *
 * @author anandaanugrah
 */
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class KoneksiDatabase {

    private static Connection koneksi;

    public static Connection getConnection() {

        if (koneksi == null) {

            try {

                String url = "jdbc:mysql://localhost:3306/db_siswa";
                String user = "dbuser";
                String password = "******";

                koneksi = DriverManager.getConnection(url, user, password);

                System.out.println("Koneksi berhasil");

            } catch (Exception e) {

                JOptionPane.showMessageDialog(null,
                        "Koneksi gagal : " + e.getMessage());

            }

        }

        return koneksi;

    }

}
