package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.OrderStatusHistoryDao;
import com.tcs.zipnest.entity.OrderStatusHistory;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcOrderStatusHistoryDao implements OrderStatusHistoryDao {

    private static final String INSERT =
            "INSERT INTO order_status_history (order_id, status, changed_by, note, changed_at) "
            + "VALUES (?, ?, ?, ?, COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM order_status_history WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM order_status_history ORDER BY id";
    private static final String UPDATE =
            "UPDATE order_status_history SET "
            + "order_id = ?, "
            + "status = ?, "
            + "changed_by = ?, "
            + "note = ?, "
            + "changed_at = COALESCE(?, changed_at)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM order_status_history WHERE id = ?";

    private final Connection connection;

    public JdbcOrderStatusHistoryDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public OrderStatusHistory insert(OrderStatusHistory e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getOrderId());
            ps.setObject(2, e.getStatus());
            ps.setObject(3, e.getChangedBy());
            ps.setObject(4, e.getNote());
            ps.setObject(5, e.getChangedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on order_status_history: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<OrderStatusHistory> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new OrderStatusHistory())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on order_status_history: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<OrderStatusHistory> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<OrderStatusHistory> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new OrderStatusHistory()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on order_status_history: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(OrderStatusHistory e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getOrderId());
            ps.setObject(2, e.getStatus());
            ps.setObject(3, e.getChangedBy());
            ps.setObject(4, e.getNote());
            ps.setObject(5, e.getChangedAt());
            ps.setObject(6, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on order_status_history: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on order_status_history: " + ex.getMessage(), ex);
        }
    }

    private static OrderStatusHistory fill(ResultSet rs, OrderStatusHistory e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setOrderId(rs.getObject("order_id", Long.class));
        e.setStatus(rs.getString("status"));
        e.setChangedBy(rs.getObject("changed_by", Long.class));
        e.setNote(rs.getString("note"));
        e.setChangedAt(rs.getObject("changed_at", OffsetDateTime.class));
        return e;
    }
}
