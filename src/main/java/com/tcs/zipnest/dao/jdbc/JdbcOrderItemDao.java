package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.OrderItemDao;
import com.tcs.zipnest.entity.OrderItem;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcOrderItemDao implements OrderItemDao {

    private static final String INSERT =
            "INSERT INTO order_item (order_id, product_id, batch_id, product_name, quantity, mrp_paise, discount_pct, unit_price_paise, line_total_paise) "
            + "VALUES (?, ?, ?, ?, ?, ?, COALESCE(?, 0), ?, ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM order_item WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM order_item ORDER BY id";
    private static final String UPDATE =
            "UPDATE order_item SET "
            + "order_id = ?, "
            + "product_id = ?, "
            + "batch_id = ?, "
            + "product_name = ?, "
            + "quantity = ?, "
            + "mrp_paise = ?, "
            + "discount_pct = COALESCE(?, discount_pct), "
            + "unit_price_paise = ?, "
            + "line_total_paise = ?"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM order_item WHERE id = ?";

    private final Connection connection;

    public JdbcOrderItemDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public OrderItem insert(OrderItem e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getOrderId());
            ps.setObject(2, e.getProductId());
            ps.setObject(3, e.getBatchId());
            ps.setObject(4, e.getProductName());
            ps.setObject(5, e.getQuantity());
            ps.setObject(6, e.getMrpPaise());
            ps.setObject(7, e.getDiscountPct());
            ps.setObject(8, e.getUnitPricePaise());
            ps.setObject(9, e.getLineTotalPaise());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on order_item: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<OrderItem> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new OrderItem())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on order_item: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<OrderItem> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<OrderItem> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new OrderItem()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on order_item: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(OrderItem e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getOrderId());
            ps.setObject(2, e.getProductId());
            ps.setObject(3, e.getBatchId());
            ps.setObject(4, e.getProductName());
            ps.setObject(5, e.getQuantity());
            ps.setObject(6, e.getMrpPaise());
            ps.setObject(7, e.getDiscountPct());
            ps.setObject(8, e.getUnitPricePaise());
            ps.setObject(9, e.getLineTotalPaise());
            ps.setObject(10, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on order_item: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on order_item: " + ex.getMessage(), ex);
        }
    }

    private static OrderItem fill(ResultSet rs, OrderItem e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setOrderId(rs.getObject("order_id", Long.class));
        e.setProductId(rs.getObject("product_id", Long.class));
        e.setBatchId(rs.getObject("batch_id", Long.class));
        e.setProductName(rs.getString("product_name"));
        e.setQuantity(rs.getObject("quantity", Integer.class));
        e.setMrpPaise(rs.getObject("mrp_paise", Long.class));
        e.setDiscountPct(rs.getObject("discount_pct", Integer.class));
        e.setUnitPricePaise(rs.getObject("unit_price_paise", Long.class));
        e.setLineTotalPaise(rs.getObject("line_total_paise", Long.class));
        return e;
    }
}
