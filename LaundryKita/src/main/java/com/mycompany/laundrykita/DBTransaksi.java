package com.mycompany.laundrykita;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author hp
 */
public class DBTransaksi {
    
    // CREATE (INSERT) - Ditambahkan kolom tanggal otomatis dengan NOW()
    public static void insert(String nama, String layanan, int qty, int total) {
        String sql = "INSERT INTO transaksi (nama_pelanggan, layanan, qty, total, tanggal) VALUES (?, ?, ?, ?, NOW())";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.println("MASUK METHOD INSERT");

            ps.setString(1, nama);
            ps.setString(2, layanan);
            ps.setInt(3, qty);
            ps.setInt(4, total);

            int result = ps.executeUpdate();
            System.out.println("HASIL INSERT = " + result);

        } catch (Exception e) {
            System.out.println("ERROR INSERT: " + e.getMessage());
        }
    }
    
    // READ (SELECT) - Sudah benar
    public static List<Object[]> getAll() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT * FROM transaksi";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama_pelanggan"),
                    rs.getString("layanan"),
                    rs.getInt("qty"),
                    rs.getInt("total"),
                    rs.getTimestamp("tanggal")
                });
            }
        } catch (Exception e) {
            System.out.println("Select gagal: " + e.getMessage());
        }
        return list;
    }
    
    // UPDATE - Sudah benar
    public static void update(int id, String nama, String layanan, int qty, int total) {
        String sql = "UPDATE transaksi SET nama_pelanggan=?, layanan=?, qty=?, total=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, nama);
            ps.setString(2, layanan);
            ps.setInt(3, qty);
            ps.setInt(4, total);
            ps.setInt(5, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Update gagal: " + e.getMessage());
        }
    }
    
    // DELETE - Sudah benar
    public static void delete(int id) {
        String sql = "DELETE FROM transaksi WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Delete gagal: " + e.getMessage());
        }
    }
}