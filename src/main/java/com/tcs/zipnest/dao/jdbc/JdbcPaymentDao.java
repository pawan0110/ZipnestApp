package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.PaymentDao;
import com.tcs.zipnest.entity.Payment;
import com.tcs.zipnest.enums.PaymentMethod;
import com.tcs.zipnest.enums.PaymentStatus;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcPaymentDao implements PaymentDao {

    private static final String INSERT =
            "INSERT INTO payment (order_id, method, status, amount_paise, gateway_ref, failure_reason, created_at, updated_at) "
            + "VALUES (?, ?, COALESCE(?, 'PENDING'::character varying), ?, ?, ?, COALESCE(?, now()), COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM payment WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM payment ORDER BY id";
    private static final String UPDATE =
            "UPDATE payment SET "
            + "order_id = ?, "
            + "method = ?, "
            + "status = COALESCE(?, status), "
            + "amount_paise = ?, "
            + "gateway_ref = ?, "
            + "failure_reason = ?, "
            + "created_at = COALESCE(?, created_at), "
            + "updated_at = now()"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM payment WHERE id = ?";

    private final Connection connection;

    public JdbcPaymentDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Payment insert(Payment e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getOrderId());
            ps.setObject(2, JdbcUtils.name(e.getMethod()));
            ps.setObject(3, JdbcUtils.name(e.getStatus()));
            ps.setObject(4, e.getAmountPaise());
            ps.setObject(5, e.getGatewayRef());
            ps.setObject(6, e.getFailureReason());
            ps.setObject(7, e.getCreatedAt());
            ps.setObject(8, e.getUpdatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on payment: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Payment> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Payment())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on payment: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Payment> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Payment> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Payment()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on payment: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Payment e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getOrderId());
            ps.setObject(2, JdbcUtils.name(e.getMethod()));
            ps.setObject(3, JdbcUtils.name(e.getStatus()));
            ps.setObject(4, e.getAmountPaise());
            ps.setObject(5, e.getGatewayRef());
            ps.setObject(6, e.getFailureReason());
            ps.setObject(7, e.getCreatedAt());
            ps.setObject(8, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on payment: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on payment: " + ex.getMessage(), ex);
        }
    }

    private static Payment fill(ResultSet rs, Payment e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setOrderId(rs.getObject("order_id", Long.class));
        e.setMethod(JdbcUtils.toEnum(PaymentMethod.class, rs.getString("method")));
        e.setStatus(JdbcUtils.toEnum(PaymentStatus.class, rs.getString("status")));
        e.setAmountPaise(rs.getObject("amount_paise", Long.class));
        e.setGatewayRef(rs.getString("gateway_ref"));
        e.setFailureReason(rs.getString("failure_reason"));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        e.setUpdatedAt(rs.getObject("updated_at", OffsetDateTime.class));
        return e;
    }
}
