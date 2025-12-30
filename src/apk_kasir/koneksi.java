package apk_kasir;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class koneksi {
    // tambahkan port & timezone biar aman
    private String url = "jdbc:mysql://localhost:3306/kasir?useSSL=false&serverTimezone=UTC";
    private String username = "root";
    private String password = "root";
    private Connection con;

    public void connect() {
        try {
            // pakai driver baru
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, username, password);
            System.out.println("Koneksi Berhasil");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public Connection getCon() {
        return con;
    }
}
