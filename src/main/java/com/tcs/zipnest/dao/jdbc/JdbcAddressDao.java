package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.AddressDao;
import com.tcs.zipnest.entity.Address;
import com.tcs.zipnest.enums.AddressLabel;
import com.tcs.zipnest.exception.DaoException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcAddressDao implements AddressDao {

    private static final String INSERT =
            "INSERT INTO address (customer_id, label, full_name, mobile, house_no, street, landmark, latitude, longitude, is_default, is_deleted, created_at) "
            + "VALUES (?, COALESCE(?, 'HOME'::character varying), ?, ?, ?, ?, ?, ?, ?, COALESCE(?, false), COALESCE(?, false), COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM address WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM address ORDER BY id";
    private static final String UPDATE =
            "UPDATE address SET "
            + "customer_id = ?, "
            + "label = COALESCE(?, label), "
            + "full_name = ?, "
            + "mobile = ?, "
            + "house_no = ?, "
            + "street = ?, "
            + "landmark = ?, "
            + "latitude = ?, "
            + "longitude = ?, "
            + "is_default = COALESCE(?, is_default), "
            + "is_deleted = COALESCE(?, is_deleted), "
            + "created_at = COALESCE(?, created_at)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM address WHERE id = ?";

    private final Connection connection;

    public JdbcAddressDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Address insert(Address e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getCustomerId());
            ps.setObject(2, JdbcUtils.name(e.getLabel()));
            ps.setObject(3, e.getFullName());
            ps.setObject(4, e.getMobile());
            ps.setObject(5, e.getHouseNo());
            ps.setObject(6, e.getStreet());
            ps.setObject(7, e.getLandmark());
            ps.setObject(8, e.getLatitude());
            ps.setObject(9, e.getLongitude());
            ps.setObject(10, e.getIsDefault());
            ps.setObject(11, e.getIsDeleted());
            ps.setObject(12, e.getCreatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on address: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Address> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Address())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on address: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Address> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Address> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Address()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on address: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Address e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getCustomerId());
            ps.setObject(2, JdbcUtils.name(e.getLabel()));
            ps.setObject(3, e.getFullName());
            ps.setObject(4, e.getMobile());
            ps.setObject(5, e.getHouseNo());
            ps.setObject(6, e.getStreet());
            ps.setObject(7, e.getLandmark());
            ps.setObject(8, e.getLatitude());
            ps.setObject(9, e.getLongitude());
            ps.setObject(10, e.getIsDefault());
            ps.setObject(11, e.getIsDeleted());
            ps.setObject(12, e.getCreatedAt());
            ps.setObject(13, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on address: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on address: " + ex.getMessage(), ex);
        }
    }

    private static Address fill(ResultSet rs, Address e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setCustomerId(rs.getObject("customer_id", Long.class));
        e.setLabel(JdbcUtils.toEnum(AddressLabel.class, rs.getString("label")));
        e.setFullName(rs.getString("full_name"));
        e.setMobile(rs.getString("mobile"));
        e.setHouseNo(rs.getString("house_no"));
        e.setStreet(rs.getString("street"));
        e.setLandmark(rs.getString("landmark"));
        e.setLatitude(rs.getObject("latitude", BigDecimal.class));
        e.setLongitude(rs.getObject("longitude", BigDecimal.class));
        e.setIsDefault(rs.getObject("is_default", Boolean.class));
        e.setIsDeleted(rs.getObject("is_deleted", Boolean.class));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        return e;
    }
}
