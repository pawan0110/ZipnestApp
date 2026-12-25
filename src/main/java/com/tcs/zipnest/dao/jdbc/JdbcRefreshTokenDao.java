package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.RefreshTokenDao;
import com.tcs.zipnest.entity.RefreshToken;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcRefreshTokenDao implements RefreshTokenDao {

    private static final String INSERT =
            "INSERT INTO refresh_token (user_id, token_hash, expires_at, revoked_at, created_at) "
            + "VALUES (?, ?, ?, ?, COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM refresh_token WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM refresh_token ORDER BY id";
    private static final String UPDATE =
            "UPDATE refresh_token SET "
            + "user_id = ?, "
            + "token_hash = ?, "
            + "expires_at = ?, "
            + "revoked_at = ?, "
            + "created_at = COALESCE(?, created_at)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM refresh_token WHERE id = ?";

    private final Connection connection;

    public JdbcRefreshTokenDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public RefreshToken insert(RefreshToken e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getUserId());
            ps.setObject(2, e.getTokenHash());
            ps.setObject(3, e.getExpiresAt());
            ps.setObject(4, e.getRevokedAt());
            ps.setObject(5, e.getCreatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on refresh_token: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<RefreshToken> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new RefreshToken())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on refresh_token: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<RefreshToken> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<RefreshToken> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new RefreshToken()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on refresh_token: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(RefreshToken e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getUserId());
            ps.setObject(2, e.getTokenHash());
            ps.setObject(3, e.getExpiresAt());
            ps.setObject(4, e.getRevokedAt());
            ps.setObject(5, e.getCreatedAt());
            ps.setObject(6, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on refresh_token: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on refresh_token: " + ex.getMessage(), ex);
        }
    }

    private static RefreshToken fill(ResultSet rs, RefreshToken e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setUserId(rs.getObject("user_id", Long.class));
        e.setTokenHash(rs.getString("token_hash"));
        e.setExpiresAt(rs.getObject("expires_at", OffsetDateTime.class));
        e.setRevokedAt(rs.getObject("revoked_at", OffsetDateTime.class));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        return e;
    }
}
