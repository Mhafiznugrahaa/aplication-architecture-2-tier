package dao.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
// import java.sql.Date;

import config.DatabaseConnection;
import dao.BarangDao;
import model.Barang;

public class BarangDaoMySql implements BarangDao {

    @Override
    public void insert(Barang barang) {
        Connection connection = null;
        PreparedStatement statement = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "INSERT INTO barang (nama_barang, kategori, stok, tanggal_masuk) VALUES (?, ?, ?, ?)";
            statement = connection.prepareStatement(sql);
            statement.setString(1, barang.getNamaBarang());
            statement.setString(2, barang.getKategori());
            statement.setInt(3, barang.getStok());
            statement.setDate(4, java.sql.Date.valueOf(barang.getTanggalMasuk()));
            // statement.setDate(4, barang.getTanggalMasuk());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null)
                    statement.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void update(Barang barang) {
        Connection connection = null;
        PreparedStatement statement = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "UPDATE barang SET nama_barang = ?, kategori = ?, stok = ?, tanggal_masuk = ? WHERE id_barang = ?";
            statement = connection.prepareStatement(sql);
            statement.setString(1, barang.getNamaBarang());
            statement.setString(2, barang.getKategori());
            statement.setInt(3, barang.getStok());
            statement.setDate(4, java.sql.Date.valueOf(barang.getTanggalMasuk()));
            statement.setInt(5, barang.getIdBarang());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null)
                    statement.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void delete(int id) {
        Connection connection = null;
        PreparedStatement statement = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "DELETE FROM barang WHERE id_barang = ?";
            statement = connection.prepareStatement(sql);
            statement.setInt(1, id); 
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null)
                    statement.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public List<Barang> findAll() {
        List<Barang> barangList = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        try {
            connection = DatabaseConnection.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery("SELECT * FROM barang ORDER BY id_barang");
            while (resultSet.next()) {
                Barang barang = new Barang();
                barang.setIdBarang(resultSet.getInt("id_barang"));
                barang.setNamaBarang(resultSet.getString("nama_barang"));
                barang.setKategori(resultSet.getString("kategori"));
                barang.setStok(resultSet.getInt("stok"));
                barang.setTanggalMasuk(resultSet.getDate("tanggal_masuk").toLocalDate());
                barangList.add(barang);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null)
                    resultSet.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (statement != null)
                    statement.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return barangList;
    }
}
