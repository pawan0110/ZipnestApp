package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.OrderDao;
import com.tcs.zipnest.entity.Order;
import com.tcs.zipnest.enums.OrderStatus;
import com.tcs.zipnest.exception.DaoException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcOrderDao implements OrderDao {

    private static final String INSERT =
            "INSERT INTO orders (order_no, idempotency_key, customer_id, dark_store_id, address_id, delivery_address, distance_km, eta_minutes, status, mrp_total_paise, offer_discount_paise, delivery_fee_paise, payable_paise, placed_at, delivered_at, cancelled_at, cancel_reason) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, COALESCE(?, 'PLACED'::character varying), ?, COALESCE(?, 0), COALESCE(?, 0), ?, COALESCE(?, now()), ?, ?, ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM orders WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM orders ORDER BY id";
    private static final String UPDATE =
            "UPDATE orders SET "
            + "order_no = ?, "
            + "idempotency_key = ?, "
            + "customer_id = ?, "
            + "dark_store_id = ?, "
            + "address_id = ?, "
            + "delivery_address = ?, "
            + "distance_km = ?, "
            + "eta_minutes = ?, "
            + "status = COALESCE(?, status), "
            + "mrp_total_paise = ?, "
            + "offer_discount_paise = COALESCE(?, offer_discount_paise), "
            + "delivery_fee_paise = COALESCE(?, delivery_fee_paise), "
            + "payable_paise = ?, "
            + "placed_at = COALESCE(?, placed_at), "
            + "delivered_at = ?, "
            + "cancelled_at = ?, "
            + "cancel_reason = ?"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM orders WHERE id = ?";

    private final Connection connection;

    public JdbcOrderDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Order insert(Order e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getOrderNo());
            ps.setObject(2, e.getIdempotencyKey());
            ps.setObject(3, e.getCustomerId());
            ps.setObject(4, e.getDarkStoreId());
            ps.setObject(5, e.getAddressId());
            ps.setObject(6, e.getDeliveryAddress());
            ps.setObject(7, e.getDistanceKm());
            ps.setObject(8, e.getEtaMinutes());
            ps.setObject(9, JdbcUtils.name(e.getStatus()));
            ps.setObject(10, e.getMrpTotalPaise());
            ps.setObject(11, e.getOfferDiscountPaise());
            ps.setObject(12, e.getDeliveryFeePaise());
            ps.setObject(13, e.getPayablePaise());
            ps.setObject(14, e.getPlacedAt());
            ps.setObject(15, e.getDeliveredAt());
            ps.setObject(16, e.getCancelledAt());
            ps.setObject(17, e.getCancelReason());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on orders: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Order> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Order())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on orders: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Order> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Order> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Order()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on orders: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Order e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getOrderNo());
            ps.setObject(2, e.getIdempotencyKey());
            ps.setObject(3, e.getCustomerId());
            ps.setObject(4, e.getDarkStoreId());
            ps.setObject(5, e.getAddressId());
            ps.setObject(6, e.getDeliveryAddress());
            ps.setObject(7, e.getDistanceKm());
            ps.setObject(8, e.getEtaMinutes());
            ps.setObject(9, JdbcUtils.name(e.getStatus()));
            ps.setObject(10, e.getMrpTotalPaise());
            ps.setObject(11, e.getOfferDiscountPaise());
            ps.setObject(12, e.getDeliveryFeePaise());
            ps.setObject(13, e.getPayablePaise());
            ps.setObject(14, e.getPlacedAt());
            ps.setObject(15, e.getDeliveredAt());
            ps.setObject(16, e.getCancelledAt());
            ps.setObject(17, e.getCancelReason());
            ps.setObject(18, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on orders: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on orders: " + ex.getMessage(), ex);
        }
    }

    private static Order fill(ResultSet rs, Order e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setOrderNo(rs.getString("order_no"));
        e.setIdempotencyKey(rs.getString("idempotency_key"));
        e.setCustomerId(rs.getObject("customer_id", Long.class));
        e.setDarkStoreId(rs.getObject("dark_store_id", Long.class));
        e.setAddressId(rs.getObject("address_id", Long.class));
        e.setDeliveryAddress(rs.getString("delivery_address"));
        e.setDistanceKm(rs.getObject("distance_km", BigDecimal.class));
        e.setEtaMinutes(JdbcUtils.toShort(rs, "eta_minutes"));
        e.setStatus(JdbcUtils.toEnum(OrderStatus.class, rs.getString("status")));
        e.setMrpTotalPaise(rs.getObject("mrp_total_paise", Long.class));
        e.setOfferDiscountPaise(rs.getObject("offer_discount_paise", Long.class));
        e.setDeliveryFeePaise(rs.getObject("delivery_fee_paise", Long.class));
        e.setPayablePaise(rs.getObject("payable_paise", Long.class));
        e.setPlacedAt(rs.getObject("placed_at", OffsetDateTime.class));
        e.setDeliveredAt(rs.getObject("delivered_at", OffsetDateTime.class));
        e.setCancelledAt(rs.getObject("cancelled_at", OffsetDateTime.class));
        e.setCancelReason(rs.getString("cancel_reason"));
        return e;
    }
}
