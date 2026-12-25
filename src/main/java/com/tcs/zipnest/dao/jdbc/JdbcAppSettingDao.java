package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.AppSettingDao;
import com.tcs.zipnest.entity.AppSetting;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcAppSettingDao implements AppSettingDao {

    private static final String INSERT =
            "INSERT INTO app_setting (setting_key, setting_value, description, updated_at) "
            + "VALUES (?, ?, ?, COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM app_setting WHERE setting_key = ?";
    private static final String SELECT_ALL = "SELECT * FROM app_setting ORDER BY setting_key";
    private static final String UPDATE =
            "UPDATE app_setting SET "
            + "setting_value = ?, "
            + "description = ?, "
            + "updated_at = now()"
            + " WHERE setting_key = ?";
    private static final String DELETE = "DELETE FROM app_setting WHERE setting_key = ?";

    private final Connection connection;

    public JdbcAppSettingDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public AppSetting insert(AppSetting e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getSettingKey());
            ps.setObject(2, e.getSettingValue());
            ps.setObject(3, e.getDescription());
            ps.setObject(4, e.getUpdatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on app_setting: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<AppSetting> findById(String id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new AppSetting())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on app_setting: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<AppSetting> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<AppSetting> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new AppSetting()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on app_setting: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(AppSetting e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getSettingValue());
            ps.setObject(2, e.getDescription());
            ps.setObject(3, e.getSettingKey());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on app_setting: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(String id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on app_setting: " + ex.getMessage(), ex);
        }
    }

    private static AppSetting fill(ResultSet rs, AppSetting e) throws SQLException {
        e.setSettingKey(rs.getString("setting_key"));
        e.setSettingValue(rs.getString("setting_value"));
        e.setDescription(rs.getString("description"));
        e.setUpdatedAt(rs.getObject("updated_at", OffsetDateTime.class));
        return e;
    }
}
