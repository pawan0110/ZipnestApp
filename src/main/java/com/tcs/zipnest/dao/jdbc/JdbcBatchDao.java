package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.BatchDao;
import com.tcs.zipnest.entity.Batch;
import com.tcs.zipnest.enums.BatchCondition;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcBatchDao implements BatchDao {

    private static final String INSERT =
            "INSERT INTO batch (product_id, batch_no, supplier_name, purchase_date, mfg_date, expiry_date, received_qty, available_qty, reserved_qty, sold_qty, disposed_qty, condition, received_by, created_at) "
            + "VALUES (?, ?, ?, COALESCE(?, CURRENT_DATE), ?, ?, ?, ?, COALESCE(?, 0), COALESCE(?, 0), COALESCE(?, 0), COALESCE(?, 'GOOD'::character varying), ?, COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM batch WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM batch ORDER BY id";
    private static final String UPDATE =
            "UPDATE batch SET "
            + "product_id = ?, "
            + "batch_no = ?, "
            + "supplier_name = ?, "
            + "purchase_date = COALESCE(?, purchase_date), "
            + "mfg_date = ?, "
            + "expiry_date = ?, "
            + "received_qty = ?, "
            + "available_qty = ?, "
            + "reserved_qty = COALESCE(?, reserved_qty), "
            + "sold_qty = COALESCE(?, sold_qty), "
            + "disposed_qty = COALESCE(?, disposed_qty), "
            + "condition = COALESCE(?, condition), "
            + "received_by = ?, "
            + "created_at = COALESCE(?, created_at)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM batch WHERE id = ?";

    private final Connection connection;

    public JdbcBatchDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Batch insert(Batch e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getProductId());
            ps.setObject(2, e.getBatchNo());
            ps.setObject(3, e.getSupplierName());
            ps.setObject(4, e.getPurchaseDate());
            ps.setObject(5, e.getMfgDate());
            ps.setObject(6, e.getExpiryDate());
            ps.setObject(7, e.getReceivedQty());
            ps.setObject(8, e.getAvailableQty());
            ps.setObject(9, e.getReservedQty());
            ps.setObject(10, e.getSoldQty());
            ps.setObject(11, e.getDisposedQty());
            ps.setObject(12, JdbcUtils.name(e.getCondition()));
            ps.setObject(13, e.getReceivedBy());
            ps.setObject(14, e.getCreatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on batch: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Batch> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Batch())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on batch: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Batch> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Batch> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Batch()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on batch: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Batch e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getProductId());
            ps.setObject(2, e.getBatchNo());
            ps.setObject(3, e.getSupplierName());
            ps.setObject(4, e.getPurchaseDate());
            ps.setObject(5, e.getMfgDate());
            ps.setObject(6, e.getExpiryDate());
            ps.setObject(7, e.getReceivedQty());
            ps.setObject(8, e.getAvailableQty());
            ps.setObject(9, e.getReservedQty());
            ps.setObject(10, e.getSoldQty());
            ps.setObject(11, e.getDisposedQty());
            ps.setObject(12, JdbcUtils.name(e.getCondition()));
            ps.setObject(13, e.getReceivedBy());
            ps.setObject(14, e.getCreatedAt());
            ps.setObject(15, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on batch: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on batch: " + ex.getMessage(), ex);
        }
    }

    private static Batch fill(ResultSet rs, Batch e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setProductId(rs.getObject("product_id", Long.class));
        e.setBatchNo(rs.getString("batch_no"));
        e.setSupplierName(rs.getString("supplier_name"));
        e.setPurchaseDate(rs.getObject("purchase_date", LocalDate.class));
        e.setMfgDate(rs.getObject("mfg_date", LocalDate.class));
        e.setExpiryDate(rs.getObject("expiry_date", LocalDate.class));
        e.setReceivedQty(rs.getObject("received_qty", Integer.class));
        e.setAvailableQty(rs.getObject("available_qty", Integer.class));
        e.setReservedQty(rs.getObject("reserved_qty", Integer.class));
        e.setSoldQty(rs.getObject("sold_qty", Integer.class));
        e.setDisposedQty(rs.getObject("disposed_qty", Integer.class));
        e.setCondition(JdbcUtils.toEnum(BatchCondition.class, rs.getString("condition")));
        e.setReceivedBy(rs.getObject("received_by", Long.class));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        return e;
    }
}
