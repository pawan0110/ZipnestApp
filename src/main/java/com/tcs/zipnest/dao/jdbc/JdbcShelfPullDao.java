package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.ShelfPullDao;
import com.tcs.zipnest.entity.ShelfPull;
import com.tcs.zipnest.enums.ShelfPullAction;
import com.tcs.zipnest.enums.ShelfPullReason;
import com.tcs.zipnest.enums.ShelfPullStatus;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcShelfPullDao implements ShelfPullDao {

    private static final String INSERT =
            "INSERT INTO shelf_pull (batch_id, quantity, reason, action, status, requested_by, requested_at, decided_by, decided_at, reject_reason, completed_at, reference_no, notes) "
            + "VALUES (?, ?, ?, ?, COALESCE(?, 'PENDING'::character varying), ?, COALESCE(?, now()), ?, ?, ?, ?, ?, ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM shelf_pull WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM shelf_pull ORDER BY id";
    private static final String UPDATE =
            "UPDATE shelf_pull SET "
            + "batch_id = ?, "
            + "quantity = ?, "
            + "reason = ?, "
            + "action = ?, "
            + "status = COALESCE(?, status), "
            + "requested_by = ?, "
            + "requested_at = COALESCE(?, requested_at), "
            + "decided_by = ?, "
            + "decided_at = ?, "
            + "reject_reason = ?, "
            + "completed_at = ?, "
            + "reference_no = ?, "
            + "notes = ?"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM shelf_pull WHERE id = ?";

    private final Connection connection;

    public JdbcShelfPullDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public ShelfPull insert(ShelfPull e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getBatchId());
            ps.setObject(2, e.getQuantity());
            ps.setObject(3, JdbcUtils.name(e.getReason()));
            ps.setObject(4, JdbcUtils.name(e.getAction()));
            ps.setObject(5, JdbcUtils.name(e.getStatus()));
            ps.setObject(6, e.getRequestedBy());
            ps.setObject(7, e.getRequestedAt());
            ps.setObject(8, e.getDecidedBy());
            ps.setObject(9, e.getDecidedAt());
            ps.setObject(10, e.getRejectReason());
            ps.setObject(11, e.getCompletedAt());
            ps.setObject(12, e.getReferenceNo());
            ps.setObject(13, e.getNotes());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on shelf_pull: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<ShelfPull> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new ShelfPull())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on shelf_pull: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<ShelfPull> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<ShelfPull> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new ShelfPull()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on shelf_pull: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(ShelfPull e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getBatchId());
            ps.setObject(2, e.getQuantity());
            ps.setObject(3, JdbcUtils.name(e.getReason()));
            ps.setObject(4, JdbcUtils.name(e.getAction()));
            ps.setObject(5, JdbcUtils.name(e.getStatus()));
            ps.setObject(6, e.getRequestedBy());
            ps.setObject(7, e.getRequestedAt());
            ps.setObject(8, e.getDecidedBy());
            ps.setObject(9, e.getDecidedAt());
            ps.setObject(10, e.getRejectReason());
            ps.setObject(11, e.getCompletedAt());
            ps.setObject(12, e.getReferenceNo());
            ps.setObject(13, e.getNotes());
            ps.setObject(14, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on shelf_pull: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on shelf_pull: " + ex.getMessage(), ex);
        }
    }

    private static ShelfPull fill(ResultSet rs, ShelfPull e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setBatchId(rs.getObject("batch_id", Long.class));
        e.setQuantity(rs.getObject("quantity", Integer.class));
        e.setReason(JdbcUtils.toEnum(ShelfPullReason.class, rs.getString("reason")));
        e.setAction(JdbcUtils.toEnum(ShelfPullAction.class, rs.getString("action")));
        e.setStatus(JdbcUtils.toEnum(ShelfPullStatus.class, rs.getString("status")));
        e.setRequestedBy(rs.getObject("requested_by", Long.class));
        e.setRequestedAt(rs.getObject("requested_at", OffsetDateTime.class));
        e.setDecidedBy(rs.getObject("decided_by", Long.class));
        e.setDecidedAt(rs.getObject("decided_at", OffsetDateTime.class));
        e.setRejectReason(rs.getString("reject_reason"));
        e.setCompletedAt(rs.getObject("completed_at", OffsetDateTime.class));
        e.setReferenceNo(rs.getString("reference_no"));
        e.setNotes(rs.getString("notes"));
        return e;
    }
}
