package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.NotificationDao;
import com.tcs.zipnest.entity.Notification;
import com.tcs.zipnest.enums.NotificationType;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcNotificationDao implements NotificationDao {

    private static final String INSERT =
            "INSERT INTO notification (user_id, type, title, message, link_url, dedupe_key, is_read, created_at) "
            + "VALUES (?, ?, ?, ?, ?, ?, COALESCE(?, false), COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM notification WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM notification ORDER BY id";
    private static final String UPDATE =
            "UPDATE notification SET "
            + "user_id = ?, "
            + "type = ?, "
            + "title = ?, "
            + "message = ?, "
            + "link_url = ?, "
            + "dedupe_key = ?, "
            + "is_read = COALESCE(?, is_read), "
            + "created_at = COALESCE(?, created_at)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM notification WHERE id = ?";

    private final Connection connection;

    public JdbcNotificationDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Notification insert(Notification e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getUserId());
            ps.setObject(2, JdbcUtils.name(e.getType()));
            ps.setObject(3, e.getTitle());
            ps.setObject(4, e.getMessage());
            ps.setObject(5, e.getLinkUrl());
            ps.setObject(6, e.getDedupeKey());
            ps.setObject(7, e.getIsRead());
            ps.setObject(8, e.getCreatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on notification: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Notification> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Notification())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on notification: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Notification> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Notification> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Notification()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on notification: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Notification e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getUserId());
            ps.setObject(2, JdbcUtils.name(e.getType()));
            ps.setObject(3, e.getTitle());
            ps.setObject(4, e.getMessage());
            ps.setObject(5, e.getLinkUrl());
            ps.setObject(6, e.getDedupeKey());
            ps.setObject(7, e.getIsRead());
            ps.setObject(8, e.getCreatedAt());
            ps.setObject(9, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on notification: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on notification: " + ex.getMessage(), ex);
        }
    }

    private static Notification fill(ResultSet rs, Notification e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setUserId(rs.getObject("user_id", Long.class));
        e.setType(JdbcUtils.toEnum(NotificationType.class, rs.getString("type")));
        e.setTitle(rs.getString("title"));
        e.setMessage(rs.getString("message"));
        e.setLinkUrl(rs.getString("link_url"));
        e.setDedupeKey(rs.getString("dedupe_key"));
        e.setIsRead(rs.getObject("is_read", Boolean.class));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        return e;
    }
}
