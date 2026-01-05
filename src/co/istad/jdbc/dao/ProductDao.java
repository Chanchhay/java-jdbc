package co.istad.jdbc.dao;

import co.istad.jdbc.modal.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDao {
    List<Product> findAll() throws SQLException;
    //Create
    int save(Product product) throws SQLException;
    //Read

    //Update

    //Delete
}
