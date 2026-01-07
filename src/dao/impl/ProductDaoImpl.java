package dao.impl;

import config.DataSourceConfig;
import dao.ProductDao;
import domain.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDao {

    private final Connection connection;

    public ProductDaoImpl() {
        this.connection = DataSourceConfig.getConnection();
    }


    @Override
    public List<Product> findAll() throws SQLException {
        String sql = "SELECT * FROM products";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        List<Product> products = new ArrayList<>();
        while (resultSet.next()) {
            Product product = new Product();
            product.setId(resultSet.getInt("id"));
            product.setCode(resultSet.getString("code"));
            product.setName(resultSet.getString("name"));
            product.setPrice(resultSet.getBigDecimal("price"));
            product.setQty(resultSet.getInt("qty"));
            product.setStatus(resultSet.getBoolean("status"));
            products.add(product);
        }
        return products;
    }

    @Override
    public int createProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products (code, name, price, qty, status) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pstmt = connection.prepareStatement(sql);
        pstmt.setString(1, product.getCode());
        pstmt.setString(2, product.getName());
        pstmt.setBigDecimal(3, product.getPrice());
        pstmt.setInt(4, product.getQty());
        pstmt.setBoolean(5, product.getStatus());
        return pstmt.executeUpdate();

    }

}
