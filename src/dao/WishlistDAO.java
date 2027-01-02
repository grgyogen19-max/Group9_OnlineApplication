
package dao;

import database.DataConnection;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WishlistDAO {

    // Add product to wishlist
    public boolean addToWishlist(int userId, int productId) {

        String sql = "INSERT INTO wishlist (user_id, product_id) "
                   + "VALUES (?, ?)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);
            pst.setInt(2, productId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all wishlist products of a customer
    public List<Product> getWishlistProducts(int userId) {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT p.id, p.product_name, p.description, "
                   + "p.category, p.price, p.image_path, p.stock, p.status "
                   + "FROM wishlist w "
                   + "JOIN products p ON w.product_id = p.id "
                   + "WHERE w.user_id = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    Product product = new Product();

                    product.setId(rs.getInt("id"));
                    product.setProductName(rs.getString("product_name"));
                    product.setDescription(rs.getString("description"));
                    product.setCategory(rs.getString("category"));
                    product.setPrice(rs.getDouble("price"));
                    product.setImagePath(rs.getString("image_path"));
                    product.setStock(rs.getInt("stock"));
                    product.setStatus(rs.getString("status"));

                    products.add(product);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    // Remove product from wishlist
    public boolean removeFromWishlist(int userId, int productId) {

        String sql = "DELETE FROM wishlist "
                   + "WHERE user_id = ? AND product_id = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);
            pst.setInt(2, productId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
