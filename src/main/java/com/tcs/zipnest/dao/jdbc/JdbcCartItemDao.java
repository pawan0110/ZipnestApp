package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.CartItemDao;
import com.tcs.zipnest.entity.CartItem;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcCartItemDao implements CartItemDao {

    private static final String INSERT =
            "INSERT INTO cart_item (cart_id, product_id, quantity) "
            + "VALUES (?, ?, ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM cart_item WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM cart_item ORDER BY id";
    private static final String UPDATE =
            "UPDATE cart_item SET "
            + "cart_id = ?, "
            + "product_id = ?, "
            + "quantity = ?"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM cart_item WHERE id = ?";

    private final Connection connection;

    public JdbcCartItemDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public CartItem insert(CartItem e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getCartId());
            ps.setObject(2, e.getProductId());
            ps.setObject(3, e.getQuantity());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on cart_item: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<CartItem> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new CartItem())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on cart_item: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<CartItem> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<CartItem> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new CartItem()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on cart_item: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(CartItem e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getCartId());
            ps.setObject(2, e.getProductId());
            ps.setObject(3, e.getQuantity());
            ps.setObject(4, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on cart_item: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on cart_item: " + ex.getMessage(), ex);
        }
    }

    private static CartItem fill(ResultSet rs, CartItem e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setCartId(rs.getObject("cart_id", Long.class));
        e.setProductId(rs.getObject("product_id", Long.class));
        e.setQuantity(rs.getObject("quantity", Integer.class));
        return e;
    }
}
