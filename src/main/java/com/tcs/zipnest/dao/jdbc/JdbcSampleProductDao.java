package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.SampleProductDao;
import com.tcs.zipnest.entity.SampleProduct;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcSampleProductDao implements SampleProductDao {

    private static final String INSERT =
            "INSERT INTO sample_product (sku, name, category_id, brand, size_label, mrp_paise, is_food, shelf_life_days, image_url, description, is_active, created_by, created_at) "
            + "VALUES (?, ?, ?, ?, ?, ?, COALESCE(?, true), ?, ?, ?, COALESCE(?, true), ?, COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM sample_product WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM sample_product ORDER BY id";
    private static final String UPDATE =
            "UPDATE sample_product SET "
            + "sku = ?, "
            + "name = ?, "
            + "category_id = ?, "
            + "brand = ?, "
            + "size_label = ?, "
            + "mrp_paise = ?, "
            + "is_food = COALESCE(?, is_food), "
            + "shelf_life_days = ?, "
            + "image_url = ?, "
            + "description = ?, "
            + "is_active = COALESCE(?, is_active), "
            + "created_by = ?, "
            + "created_at = COALESCE(?, created_at)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM sample_product WHERE id = ?";

    private final Connection connection;

    public JdbcSampleProductDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public SampleProduct insert(SampleProduct e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getSku());
            ps.setObject(2, e.getName());
            ps.setObject(3, e.getCategoryId());
            ps.setObject(4, e.getBrand());
            ps.setObject(5, e.getSizeLabel());
            ps.setObject(6, e.getMrpPaise());
            ps.setObject(7, e.getIsFood());
            ps.setObject(8, e.getShelfLifeDays());
            ps.setObject(9, e.getImageUrl());
            ps.setObject(10, e.getDescription());
            ps.setObject(11, e.getIsActive());
            ps.setObject(12, e.getCreatedBy());
            ps.setObject(13, e.getCreatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on sample_product: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<SampleProduct> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new SampleProduct())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on sample_product: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<SampleProduct> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<SampleProduct> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new SampleProduct()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on sample_product: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(SampleProduct e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getSku());
            ps.setObject(2, e.getName());
            ps.setObject(3, e.getCategoryId());
            ps.setObject(4, e.getBrand());
            ps.setObject(5, e.getSizeLabel());
            ps.setObject(6, e.getMrpPaise());
            ps.setObject(7, e.getIsFood());
            ps.setObject(8, e.getShelfLifeDays());
            ps.setObject(9, e.getImageUrl());
            ps.setObject(10, e.getDescription());
            ps.setObject(11, e.getIsActive());
            ps.setObject(12, e.getCreatedBy());
            ps.setObject(13, e.getCreatedAt());
            ps.setObject(14, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on sample_product: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on sample_product: " + ex.getMessage(), ex);
        }
    }

    private static SampleProduct fill(ResultSet rs, SampleProduct e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setSku(rs.getString("sku"));
        e.setName(rs.getString("name"));
        e.setCategoryId(rs.getObject("category_id", Long.class));
        e.setBrand(rs.getString("brand"));
        e.setSizeLabel(rs.getString("size_label"));
        e.setMrpPaise(rs.getObject("mrp_paise", Long.class));
        e.setIsFood(rs.getObject("is_food", Boolean.class));
        e.setShelfLifeDays(rs.getObject("shelf_life_days", Integer.class));
        e.setImageUrl(rs.getString("image_url"));
        e.setDescription(rs.getString("description"));
        e.setIsActive(rs.getObject("is_active", Boolean.class));
        e.setCreatedBy(rs.getObject("created_by", Long.class));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        return e;
    }
}
