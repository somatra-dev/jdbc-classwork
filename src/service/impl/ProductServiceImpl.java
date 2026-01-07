package service.impl;

import dao.ProductDao;
import dao.impl.ProductDaoImpl;
import domain.Product;
import service.ProductService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;

    public ProductServiceImpl() {
        productDao = new ProductDaoImpl();
    }

    @Override
    public List<Product> getAllProducts() {
        try {
            return productDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void createProduct(String code, String name, BigDecimal price, Integer qty) {
        Product product = new Product(code, name, price, qty, true);
        try {
            productDao.createProduct(product);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
