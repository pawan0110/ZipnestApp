package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.AdminDao;
import com.tcs.zipnest.entity.Admin;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcAdminDao implements AdminDao {

    private static final String INSERT =
            "INSERT INTO admin (user_id, admin_code, designation, office_phone) "
            + "VALUES (?, ?, ?, ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM admin WHERE user_id = ?";
    private static final String SELECT_ALL = "SELECT * FROM admin ORDER BY user_id";
    private static final String UPDATE =
            "UPDATE admin SET "
            + "admin_code = ?, "
            + "designation = ?, "
            + "office_phone = ?"
            + " WHERE user_id = ?";
    private static final String DELETE = "DELETE FROM admin WHERE user_id = ?";

    private final Connection connection;

    public JdbcAdminDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Admin insert(Admin e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getUserId());
            ps.setObject(2, e.getAdminCode());
            ps.setObject(3, e.getDesignation());
            ps.setObject(4, e.getOfficePhone());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on admin: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Admin> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Admin())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on admin: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Admin> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Admin> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Admin()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on admin: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Admin e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getAdminCode());
            ps.setObject(2, e.getDesignation());
            ps.setObject(3, e.getOfficePhone());
            ps.setObject(4, e.getUserId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on admin: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on admin: " + ex.getMessage(), ex);
        }
    }

    private static Admin fill(ResultSet rs, Admin e) throws SQLException {
        e.setUserId(rs.getObject("user_id", Long.class));
        e.setAdminCode(rs.getString("admin_code"));
        e.setDesignation(rs.getString("designation"));
        e.setOfficePhone(rs.getString("office_phone"));
        return e;
    }
}
