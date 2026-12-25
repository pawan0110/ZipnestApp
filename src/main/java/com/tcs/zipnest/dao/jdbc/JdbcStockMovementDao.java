package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.StockMovementDao;
import com.tcs.zipnest.entity.StockMovement;
import com.tcs.zipnest.enums.StockMovementType;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcStockMovementDao implements StockMovementDao {

    private static final String INSERT =
            "INSERT INTO stock_movement (batch_id, type, quantity, order_item_id, shelf_pull_id, created_by, note, created_at) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM stock_movement WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM stock_movement ORDER BY id";
    private static final String UPDATE =
            "UPDATE stock_movement SET "
            + "batch_id = ?, "
            + "type = ?, "
            + "quantity = ?, "
            + "order_item_id = ?, "
            + "shelf_pull_id = ?, "
            + "created_by = ?, "
            + "note = ?, "
            + "created_at = COALESCE(?, created_at)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM stock_movement WHERE id = ?";

    private final Connection connection;

    public JdbcStockMovementDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public StockMovement insert(StockMovement e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getBatchId());
            ps.setObject(2, JdbcUtils.name(e.getType()));
            ps.setObject(3, e.getQuantity());
            ps.setObject(4, e.getOrderItemId());
            ps.setObject(5, e.getShelfPullId());
            ps.setObject(6, e.getCreatedBy());
            ps.setObject(7, e.getNote());
            ps.setObject(8, e.getCreatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on stock_movement: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<StockMovement> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new StockMovement())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on stock_movement: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<StockMovement> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<StockMovement> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new StockMovement()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on stock_movement: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(StockMovement e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getBatchId());
            ps.setObject(2, JdbcUtils.name(e.getType()));
            ps.setObject(3, e.getQuantity());
            ps.setObject(4, e.getOrderItemId());
            ps.setObject(5, e.getShelfPullId());
            ps.setObject(6, e.getCreatedBy());
            ps.setObject(7, e.getNote());
            ps.setObject(8, e.getCreatedAt());
            ps.setObject(9, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on stock_movement: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on stock_movement: " + ex.getMessage(), ex);
        }
    }

    private static StockMovement fill(ResultSet rs, StockMovement e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setBatchId(rs.getObject("batch_id", Long.class));
        e.setType(JdbcUtils.toEnum(StockMovementType.class, rs.getString("type")));
        e.setQuantity(rs.getObject("quantity", Integer.class));
        e.setOrderItemId(rs.getObject("order_item_id", Long.class));
        e.setShelfPullId(rs.getObject("shelf_pull_id", Long.class));
        e.setCreatedBy(rs.getObject("created_by", Long.class));
        e.setNote(rs.getString("note"));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        return e;
    }
}
