package service;

import java.util.List;

import model.Barang;

public interface BarangService {
    void createBarang(Barang barang);

    void UpdateBarang(Barang barang);

    void deleteBarang(Barang barang);

    List<Barang> getAllBarang();
}