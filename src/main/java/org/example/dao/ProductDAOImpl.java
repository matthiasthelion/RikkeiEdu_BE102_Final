package org.example.dao;

import org.example.models.Product;
import org.example.models.Product;
import org.example.utils.DBConnectionUtil;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO{

    @Override
    public List<Product> getAllProduct() {
        List<Product> products = new ArrayList<>();
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;

        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from product;");
            rs = cs.executeQuery();
            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setBrand(rs.getString("brand"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                products.add(product);
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return products;
    }

    @Override
    public Product getProductById(int id) {
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;
        Product product = new Product();
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from product where id = ?;");
            cs.setInt(1, id);
            rs = cs.executeQuery();
            while (rs.next()) {

                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setBrand(rs.getString("brand"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return product;
    }

    public List<Product> getProductsByBrand(String brand) {
        List<Product> products = new ArrayList<>();
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;

        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from product where upper(brand) = upper(?);");
            cs.setString(1, brand);
            rs = cs.executeQuery();
            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setBrand(rs.getString("brand"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                products.add(product);
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return products;
    }

    public List<Product> getProductsByPriceRange(double minPrice, double maxPrice) {
        List<Product> products = new ArrayList<>();
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;

        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from product where price between ? and ?;");
            cs.setDouble(1, minPrice);
            cs.setDouble(2, maxPrice);
            rs = cs.executeQuery();
            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setBrand(rs.getString("brand"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                products.add(product);
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return products;
    }

    public List<Product> getProductsInStock() {
        List<Product> products = new ArrayList<>();
        Connection con;
        CallableStatement cs = null;
        ResultSet rs = null;

        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("select * from product where stock > 0;");
            rs = cs.executeQuery();
            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setBrand(rs.getString("brand"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                products.add(product);
            }
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,rs);
        }
        return products;
    }

    @Override
    public void addProduct(Product product) {
        Connection con;
        CallableStatement cs = null;
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("insert into product (name, brand, price, stock) values (?,?,?,?);");
            cs.setString(1, product.getName());
            cs.setString(2, product.getBrand());
            cs.setDouble(3, product.getPrice());
            cs.setInt(4, product.getStock());

            int rs = cs.executeUpdate();
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,null);
        }
        return;
    }

    @Override
    public void updateProduct(Product product) {
        Connection con;
        CallableStatement cs = null;
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("update product set name = ?, brand = ?, price = ? where id = ?;");
            cs.setString(1, product.getName());
            cs.setString(2, product.getBrand());
            cs.setDouble(3, product.getPrice());
            cs.setInt(4, product.getId());

            int rs = cs.executeUpdate();
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,null);
        }
        return;
    }

    @Override
    public void deleteProduct(int id) {
        Connection con;
        CallableStatement cs = null;
        con = DBConnectionUtil.getConnection();
        try {
            cs = con.prepareCall("delete from product where id = ?;");
            cs.setInt(1, id);

            int rs = cs.executeUpdate();
        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }finally {
            DBConnectionUtil.closeAll(con,cs,null);
        }
        return;
    }

    @Override
    public void deleteAllProduct() {

    }
}
