package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.ProductDao;
import com.tcs.zipnest.entity.Product;
import com.tcs.zipnest.enums.ProductStatus;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcProductDao implements ProductDao {

    private static final String INSERT =
            "INSERT INTO product (dark_store_id, sample_product_id, mrp_paise, reorder_level, status, listed_by, created_at) "
            + "VALUES (?, ?, ?, COALESCE(?, 10), COALESCE(?, 'ACTIVE'::character varying), ?, COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM product WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM product ORDER BY id";
    private static final String UPDATE =
            "UPDATE product SET "
            + "dark_store_id = ?, "
            + "sample_product_id = ?, "
            + "mrp_paise = ?, "
            + "reorder_level = COALESCE(?, reorder_level), "
            + "status = COALESCE(?, status), "
            + "listed_by = ?, "
            + "created_at = COALESCE(?, created_at)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM product WHERE id = ?";

    private final Connection connection;

    public JdbcProductDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Product insert(Product e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getDarkStoreId());
            ps.setObject(2, e.getSampleProductId());
            ps.setObject(3, e.getMrpPaise());
            ps.setObject(4, e.getReorderLevel());
            ps.setObject(5, JdbcUtils.name(e.getStatus()));
            ps.setObject(6, e.getListedBy());
            ps.setObject(7, e.getCreatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on product: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Product> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Product())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on product: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Product> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Product> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Product()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on product: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Product e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getDarkStoreId());
            ps.setObject(2, e.getSampleProductId());
            ps.setObject(3, e.getMrpPaise());
            ps.setObject(4, e.getReorderLevel());
            ps.setObject(5, JdbcUtils.name(e.getStatus()));
            ps.setObject(6, e.getListedBy());
            ps.setObject(7, e.getCreatedAt());
            ps.setObject(8, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on product: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on product: " + ex.getMessage(), ex);
        }
    }

    private static Product fill(ResultSet rs, Product e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setDarkStoreId(rs.getObject("dark_store_id", Long.class));
        e.setSampleProductId(rs.getObject("sample_product_id", Long.class));
        e.setMrpPaise(rs.getObject("mrp_paise", Long.class));
        e.setReorderLevel(rs.getObject("reorder_level", Integer.class));
        e.setStatus(JdbcUtils.toEnum(ProductStatus.class, rs.getString("status")));
        e.setListedBy(rs.getObject("listed_by", Long.class));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        return e;
    }
}
