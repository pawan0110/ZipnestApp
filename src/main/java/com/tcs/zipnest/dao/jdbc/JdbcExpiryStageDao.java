package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.ExpiryStageDao;
import com.tcs.zipnest.entity.ExpiryStage;
import com.tcs.zipnest.enums.ExpiryStageCode;
import com.tcs.zipnest.exception.DaoException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcExpiryStageDao implements ExpiryStageDao {

    private static final String INSERT =
            "INSERT INTO expiry_stage (code, min_used_pct, discount_pct, sort_order) "
            + "VALUES (?, ?, ?, ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM expiry_stage WHERE code = ?";
    private static final String SELECT_ALL = "SELECT * FROM expiry_stage ORDER BY code";
    private static final String UPDATE =
            "UPDATE expiry_stage SET "
            + "min_used_pct = ?, "
            + "discount_pct = ?, "
            + "sort_order = ?"
            + " WHERE code = ?";
    private static final String DELETE = "DELETE FROM expiry_stage WHERE code = ?";

    private final Connection connection;

    public JdbcExpiryStageDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public ExpiryStage insert(ExpiryStage e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, JdbcUtils.name(e.getCode()));
            ps.setObject(2, e.getMinUsedPct());
            ps.setObject(3, e.getDiscountPct());
            ps.setObject(4, e.getSortOrder());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on expiry_stage: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<ExpiryStage> findById(ExpiryStageCode id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id.name());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new ExpiryStage())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on expiry_stage: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<ExpiryStage> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<ExpiryStage> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new ExpiryStage()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on expiry_stage: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(ExpiryStage e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getMinUsedPct());
            ps.setObject(2, e.getDiscountPct());
            ps.setObject(3, e.getSortOrder());
            ps.setObject(4, JdbcUtils.name(e.getCode()));
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on expiry_stage: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(ExpiryStageCode id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id.name());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on expiry_stage: " + ex.getMessage(), ex);
        }
    }

    private static ExpiryStage fill(ResultSet rs, ExpiryStage e) throws SQLException {
        e.setCode(JdbcUtils.toEnum(ExpiryStageCode.class, rs.getString("code")));
        e.setMinUsedPct(rs.getObject("min_used_pct", BigDecimal.class));
        e.setDiscountPct(rs.getObject("discount_pct", Integer.class));
        e.setSortOrder(JdbcUtils.toShort(rs, "sort_order"));
        return e;
    }
}
