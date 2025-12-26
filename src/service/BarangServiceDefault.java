package service;

import java.util.List;

import dao.BarangDao;
import dao.mysql.BarangDaoMySql;
import model.Barang;

public class BarangServiceDefault implements BarangService {
    private final BarangDao barangDao = new BarangDaoMySql();

    @Override
    public void createBarang(Barang barang) {
        barangDao.insert(barang);
    }

    @Override
    public void UpdateBarang(Barang barang) {
        barangDao.update(barang);
    }

    @Override
    public void deleteBarang(Barang barang) {
        barangDao.delete(barang.getIdBarang());
    }

    @Override
    public List<Barang> getAllBarang() {
        return barangDao.findAll();
    }
}