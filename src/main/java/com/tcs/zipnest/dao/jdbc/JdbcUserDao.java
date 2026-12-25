package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.UserDao;
import com.tcs.zipnest.entity.User;
import com.tcs.zipnest.enums.UserPreferredLanguage;
import com.tcs.zipnest.enums.UserRole;
import com.tcs.zipnest.enums.UserStatus;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcUserDao implements UserDao {

    private static final String INSERT =
            "INSERT INTO users (full_name, email, mobile, password_hash, role, status, preferred_language, failed_logins, locked_until, last_login_at, created_at, updated_at) "
            + "VALUES (?, ?, ?, ?, ?, COALESCE(?, 'ACTIVE'::character varying), COALESCE(?, 'en'::bpchar), COALESCE(?, 0), ?, ?, COALESCE(?, now()), COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM users WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM users ORDER BY id";
    private static final String UPDATE =
            "UPDATE users SET "
            + "full_name = ?, "
            + "email = ?, "
            + "mobile = ?, "
            + "password_hash = ?, "
            + "role = ?, "
            + "status = COALESCE(?, status), "
            + "preferred_language = COALESCE(?, preferred_language), "
            + "failed_logins = COALESCE(?, failed_logins), "
            + "locked_until = ?, "
            + "last_login_at = ?, "
            + "created_at = COALESCE(?, created_at), "
            + "updated_at = now()"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM users WHERE id = ?";

    private final Connection connection;

    public JdbcUserDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public User insert(User e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getFullName());
            ps.setObject(2, e.getEmail());
            ps.setObject(3, e.getMobile());
            ps.setObject(4, e.getPasswordHash());
            ps.setObject(5, JdbcUtils.name(e.getRole()));
            ps.setObject(6, JdbcUtils.name(e.getStatus()));
            ps.setObject(7, JdbcUtils.name(e.getPreferredLanguage()));
            ps.setObject(8, e.getFailedLogins());
            ps.setObject(9, e.getLockedUntil());
            ps.setObject(10, e.getLastLoginAt());
            ps.setObject(11, e.getCreatedAt());
            ps.setObject(12, e.getUpdatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on users: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<User> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new User())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on users: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<User> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<User> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new User()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on users: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(User e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getFullName());
            ps.setObject(2, e.getEmail());
            ps.setObject(3, e.getMobile());
            ps.setObject(4, e.getPasswordHash());
            ps.setObject(5, JdbcUtils.name(e.getRole()));
            ps.setObject(6, JdbcUtils.name(e.getStatus()));
            ps.setObject(7, JdbcUtils.name(e.getPreferredLanguage()));
            ps.setObject(8, e.getFailedLogins());
            ps.setObject(9, e.getLockedUntil());
            ps.setObject(10, e.getLastLoginAt());
            ps.setObject(11, e.getCreatedAt());
            ps.setObject(12, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on users: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on users: " + ex.getMessage(), ex);
        }
    }

    private static User fill(ResultSet rs, User e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setFullName(rs.getString("full_name"));
        e.setEmail(rs.getString("email"));
        e.setMobile(rs.getString("mobile"));
        e.setPasswordHash(rs.getString("password_hash"));
        e.setRole(JdbcUtils.toEnum(UserRole.class, rs.getString("role")));
        e.setStatus(JdbcUtils.toEnum(UserStatus.class, rs.getString("status")));
        e.setPreferredLanguage(JdbcUtils.toEnum(UserPreferredLanguage.class, rs.getString("preferred_language")));
        e.setFailedLogins(JdbcUtils.toShort(rs, "failed_logins"));
        e.setLockedUntil(rs.getObject("locked_until", OffsetDateTime.class));
        e.setLastLoginAt(rs.getObject("last_login_at", OffsetDateTime.class));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        e.setUpdatedAt(rs.getObject("updated_at", OffsetDateTime.class));
        return e;
    }
}
