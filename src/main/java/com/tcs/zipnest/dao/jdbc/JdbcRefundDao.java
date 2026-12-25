package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.RefundDao;
import com.tcs.zipnest.entity.Refund;
import com.tcs.zipnest.enums.RefundStatus;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcRefundDao implements RefundDao {

    private static final String INSERT =
            "INSERT INTO refund (payment_id, amount_paise, reason, status, created_at, completed_at) "
            + "VALUES (?, ?, ?, COALESCE(?, 'INITIATED'::character varying), COALESCE(?, now()), ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM refund WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM refund ORDER BY id";
    private static final String UPDATE =
            "UPDATE refund SET "
            + "payment_id = ?, "
            + "amount_paise = ?, "
            + "reason = ?, "
            + "status = COALESCE(?, status), "
            + "created_at = COALESCE(?, created_at), "
            + "completed_at = ?"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM refund WHERE id = ?";

    private final Connection connection;

    public JdbcRefundDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Refund insert(Refund e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getPaymentId());
            ps.setObject(2, e.getAmountPaise());
            ps.setObject(3, e.getReason());
            ps.setObject(4, JdbcUtils.name(e.getStatus()));
            ps.setObject(5, e.getCreatedAt());
            ps.setObject(6, e.getCompletedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on refund: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Refund> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Refund())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on refund: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Refund> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Refund> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Refund()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on refund: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Refund e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getPaymentId());
            ps.setObject(2, e.getAmountPaise());
            ps.setObject(3, e.getReason());
            ps.setObject(4, JdbcUtils.name(e.getStatus()));
            ps.setObject(5, e.getCreatedAt());
            ps.setObject(6, e.getCompletedAt());
            ps.setObject(7, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on refund: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on refund: " + ex.getMessage(), ex);
        }
    }

    private static Refund fill(ResultSet rs, Refund e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setPaymentId(rs.getObject("payment_id", Long.class));
        e.setAmountPaise(rs.getObject("amount_paise", Long.class));
        e.setReason(rs.getString("reason"));
        e.setStatus(JdbcUtils.toEnum(RefundStatus.class, rs.getString("status")));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        e.setCompletedAt(rs.getObject("completed_at", OffsetDateTime.class));
        return e;
    }
}
