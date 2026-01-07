package dao;

import domain.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDao {

    List<Product> findAll() throws SQLException;

    int createProduct(Product product) throws SQLException;

}
