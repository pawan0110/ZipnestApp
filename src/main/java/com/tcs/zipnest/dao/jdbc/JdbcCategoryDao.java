package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.CategoryDao;
import com.tcs.zipnest.entity.Category;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcCategoryDao implements CategoryDao {

    private static final String INSERT =
            "INSERT INTO category (name, sort_order, is_active) "
            + "VALUES (?, COALESCE(?, 0), COALESCE(?, true)) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM category WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM category ORDER BY id";
    private static final String UPDATE =
            "UPDATE category SET "
            + "name = ?, "
            + "sort_order = COALESCE(?, sort_order), "
            + "is_active = COALESCE(?, is_active)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM category WHERE id = ?";

    private final Connection connection;

    public JdbcCategoryDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Category insert(Category e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getName());
            ps.setObject(2, e.getSortOrder());
            ps.setObject(3, e.getIsActive());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on category: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Category> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Category())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on category: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Category> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Category> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Category()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on category: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Category e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getName());
            ps.setObject(2, e.getSortOrder());
            ps.setObject(3, e.getIsActive());
            ps.setObject(4, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on category: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on category: " + ex.getMessage(), ex);
        }
    }

    private static Category fill(ResultSet rs, Category e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setName(rs.getString("name"));
        e.setSortOrder(JdbcUtils.toShort(rs, "sort_order"));
        e.setIsActive(rs.getObject("is_active", Boolean.class));
        return e;
    }
}
