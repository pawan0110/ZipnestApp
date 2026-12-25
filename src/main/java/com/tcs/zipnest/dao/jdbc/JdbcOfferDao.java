package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.OfferDao;
import com.tcs.zipnest.entity.Offer;
import com.tcs.zipnest.enums.ExpiryStageCode;
import com.tcs.zipnest.enums.OfferStatus;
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

public class JdbcOfferDao implements OfferDao {

    private static final String INSERT =
            "INSERT INTO offer (batch_id, stage_code, discount_pct, status, requested_by, requested_at, decided_by, decided_at, reject_reason, valid_until) "
            + "VALUES (?, ?, ?, COALESCE(?, 'PENDING'::character varying), ?, COALESCE(?, now()), ?, ?, ?, ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM offer WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM offer ORDER BY id";
    private static final String UPDATE =
            "UPDATE offer SET "
            + "batch_id = ?, "
            + "stage_code = ?, "
            + "discount_pct = ?, "
            + "status = COALESCE(?, status), "
            + "requested_by = ?, "
            + "requested_at = COALESCE(?, requested_at), "
            + "decided_by = ?, "
            + "decided_at = ?, "
            + "reject_reason = ?, "
            + "valid_until = ?"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM offer WHERE id = ?";

    private final Connection connection;

    public JdbcOfferDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Offer insert(Offer e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getBatchId());
            ps.setObject(2, JdbcUtils.name(e.getStageCode()));
            ps.setObject(3, e.getDiscountPct());
            ps.setObject(4, JdbcUtils.name(e.getStatus()));
            ps.setObject(5, e.getRequestedBy());
            ps.setObject(6, e.getRequestedAt());
            ps.setObject(7, e.getDecidedBy());
            ps.setObject(8, e.getDecidedAt());
            ps.setObject(9, e.getRejectReason());
            ps.setObject(10, e.getValidUntil());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on offer: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Offer> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Offer())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on offer: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Offer> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Offer> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Offer()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on offer: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Offer e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getBatchId());
            ps.setObject(2, JdbcUtils.name(e.getStageCode()));
            ps.setObject(3, e.getDiscountPct());
            ps.setObject(4, JdbcUtils.name(e.getStatus()));
            ps.setObject(5, e.getRequestedBy());
            ps.setObject(6, e.getRequestedAt());
            ps.setObject(7, e.getDecidedBy());
            ps.setObject(8, e.getDecidedAt());
            ps.setObject(9, e.getRejectReason());
            ps.setObject(10, e.getValidUntil());
            ps.setObject(11, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on offer: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on offer: " + ex.getMessage(), ex);
        }
    }

    private static Offer fill(ResultSet rs, Offer e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setBatchId(rs.getObject("batch_id", Long.class));
        e.setStageCode(JdbcUtils.toEnum(ExpiryStageCode.class, rs.getString("stage_code")));
        e.setDiscountPct(rs.getObject("discount_pct", Integer.class));
        e.setStatus(JdbcUtils.toEnum(OfferStatus.class, rs.getString("status")));
        e.setRequestedBy(rs.getObject("requested_by", Long.class));
        e.setRequestedAt(rs.getObject("requested_at", OffsetDateTime.class));
        e.setDecidedBy(rs.getObject("decided_by", Long.class));
        e.setDecidedAt(rs.getObject("decided_at", OffsetDateTime.class));
        e.setRejectReason(rs.getString("reject_reason"));
        e.setValidUntil(rs.getObject("valid_until", LocalDate.class));
        return e;
    }
}
