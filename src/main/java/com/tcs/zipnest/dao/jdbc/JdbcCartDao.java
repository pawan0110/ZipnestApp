package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.CartDao;
import com.tcs.zipnest.entity.Cart;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcCartDao implements CartDao {

    private static final String INSERT =
            "INSERT INTO cart (customer_id, dark_store_id, updated_at) "
            + "VALUES (?, ?, COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM cart WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM cart ORDER BY id";
    private static final String UPDATE =
            "UPDATE cart SET "
            + "customer_id = ?, "
            + "dark_store_id = ?, "
            + "updated_at = now()"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM cart WHERE id = ?";

    private final Connection connection;

    public JdbcCartDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Cart insert(Cart e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getCustomerId());
            ps.setObject(2, e.getDarkStoreId());
            ps.setObject(3, e.getUpdatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on cart: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Cart> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Cart())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on cart: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Cart> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Cart> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Cart()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on cart: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Cart e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getCustomerId());
            ps.setObject(2, e.getDarkStoreId());
            ps.setObject(3, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on cart: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on cart: " + ex.getMessage(), ex);
        }
    }

    private static Cart fill(ResultSet rs, Cart e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setCustomerId(rs.getObject("customer_id", Long.class));
        e.setDarkStoreId(rs.getObject("dark_store_id", Long.class));
        e.setUpdatedAt(rs.getObject("updated_at", OffsetDateTime.class));
        return e;
    }
}
