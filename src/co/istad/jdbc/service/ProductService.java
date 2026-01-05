package co.istad.jdbc.service;

import co.istad.jdbc.modal.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductService {

    public List<Product> findAll();
    void save(Product product);
}
