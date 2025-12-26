package dao;

import java.util.List;

import model.Barang;

public interface BarangDao {
    void insert(Barang barang);

    void update(Barang barang);

    void delete(int id);

    List<Barang> findAll();
}