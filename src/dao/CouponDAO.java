
package dao;

import database.DataConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Coupon;

public class CouponDAO {

    // AUTOMATICALLY DEACTIVATE EXPIRED COUPONS
    public void updateExpiredCoupons() {

        String sql = "UPDATE coupons "
                + "SET status = 'Inactive' "
                + "WHERE expiry_date < CURRENT_DATE() "
                + "AND status = 'Active'";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            int updated = pst.executeUpdate();

            if (updated > 0) {
                System.out.println(
                        updated + " expired coupon(s) deactivated.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // GET ALL COUPONS
    public List<Coupon> getAllCoupons() {

        updateExpiredCoupons();

        List<Coupon> coupons = new ArrayList<>();

        String sql = "SELECT * FROM coupons ORDER BY id DESC";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                coupons.add(mapCoupon(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return coupons;
    }

    // ADD NEW COUPON
    public boolean addCoupon(Coupon coupon) {

        String sql = "INSERT INTO coupons "
                + "(promo_code, discount, type, min_orders, expiry_date, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, coupon.getPromoCode());
            pst.setDouble(2, coupon.getDiscount());
            pst.setString(3, coupon.getType());
            pst.setDouble(4, coupon.getMinOrders());
            pst.setDate(5, coupon.getExpiryDate());
            pst.setString(6, coupon.getStatus());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // GET USED COUPONS FOR A CUSTOMER
    public List<Coupon> getUsedCouponsByUserId(int userId) {

        List<Coupon> coupons = new ArrayList<>();

        String sql = "SELECT c.* FROM coupons c "
                + "INNER JOIN used_coupons u ON c.id = u.coupon_id "
                + "WHERE u.user_id = ? "
                + "ORDER BY u.used_at DESC";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {
                    coupons.add(mapCoupon(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return coupons;
    }

    // GET EXPIRED COUPONS
    public List<Coupon> getExpiredCoupons() {

        updateExpiredCoupons();

        List<Coupon> coupons = new ArrayList<>();

        String sql = "SELECT * FROM coupons "
                + "WHERE expiry_date < CURRENT_DATE() "
                + "ORDER BY expiry_date DESC";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                coupons.add(mapCoupon(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return coupons;
    }

    // FIND COUPON BY PROMO CODE
    public Coupon getCouponByPromoCode(String promoCode) {

        updateExpiredCoupons();

        String sql = "SELECT * FROM coupons WHERE promo_code = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, promoCode.trim());

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    return mapCoupon(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // RECORD USED COUPON
    public boolean recordCouponUsage(int userId, int couponId) {

        String sql = "INSERT INTO used_coupons (user_id, coupon_id) "
                + "VALUES (?, ?)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);
            pst.setInt(2, couponId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // CONVERT DATABASE ROW INTO COUPON MODEL
    private Coupon mapCoupon(ResultSet rs) throws SQLException {

        Coupon coupon = new Coupon();

        coupon.setId(rs.getInt("id"));
        coupon.setPromoCode(rs.getString("promo_code"));
        coupon.setDiscount(rs.getDouble("discount"));
        coupon.setType(rs.getString("type"));
        coupon.setMinOrders(rs.getDouble("min_orders"));
        coupon.setExpiryDate(rs.getDate("expiry_date"));
        coupon.setStatus(rs.getString("status"));

        return coupon;
    }
}
