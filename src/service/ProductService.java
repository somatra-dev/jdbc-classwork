package service;

import domain.Product;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    void createProduct(String code, String name, BigDecimal price, Integer qty);

}
