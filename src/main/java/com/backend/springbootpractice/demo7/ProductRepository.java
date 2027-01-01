package com.backend.springbootpractice.demo7;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
public class ProductRepository {
    private final JdbcTemplate jdbcTemplate;

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(Product product) {
        String sql = "INSERT INTO products(id , name , price , quantity , category) VALUES(?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory());
    }

    public int update(int id, Product product) {
        String sql = "UPDATE products SET name = ? , price = ? , quantity = ? , category = ? WHERE id = ?";
        return jdbcTemplate.update(sql,
                product.getName(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory(),
                id);
    }

    public int deleteById(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }

    public int patchProduct(int id, Map<String, Object> updates) {

        if (updates.isEmpty()) {
            return 0;
        }

        StringBuilder sql = new StringBuilder("UPDATE products SET ");
        List<Object> values = new ArrayList<>();

        for (Map.Entry<String, Object> entry : updates.entrySet()) {

            String column = entry.getKey();

            if (!List.of("name", "price", "quantity", "category").contains(column)) {
                throw new IllegalArgumentException("Invalid column: " + column);
            }

            sql.append(column).append(" = ?, ");
            values.add(entry.getValue());
        }

        sql.setLength(sql.length() - 2);

        sql.append(" WHERE id = ?");
        values.add(id);

        return jdbcTemplate.update(sql.toString(), values.toArray());
    }

    public List<Product> findAll() {
        String sql = "SELECT * FROM products";
        RowMapper<Product> rowMapper = ((rs, rowNum) -> {
            return new Product(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"), rs.getInt("quantity"), rs.getString("category"));
        });
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Product findById(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        RowMapper<Product> rowMapper = ((rs, rowNum) -> {
            return new Product(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"), rs.getInt("quantity"), rs.getString("category"));
        });
        return jdbcTemplate.queryForObject(sql, rowMapper, id);
    }

    public List<Product> findByCategory(String category) {
        String sql = "SELECT * FROM products WHERE category = ?";
        RowMapper<Product> rowMapper = ((rs, rowNum) -> {
            return new Product(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"), rs.getInt("quantity"), rs.getString("category"));
        });
        return jdbcTemplate.query(sql, rowMapper, category);
    }
}
