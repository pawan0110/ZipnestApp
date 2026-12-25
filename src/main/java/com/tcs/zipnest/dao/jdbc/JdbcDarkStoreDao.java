package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.DarkStoreDao;
import com.tcs.zipnest.entity.DarkStore;
import com.tcs.zipnest.enums.DarkStoreStatus;
import com.tcs.zipnest.exception.DaoException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcDarkStoreDao implements DarkStoreDao {

    private static final String INSERT =
            "INSERT INTO dark_store (code, name, admin_id, address_line, city, latitude, longitude, service_radius_km, contact_phone, opens_at, closes_at, status, created_at) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, COALESCE(?, 10), ?, COALESCE(?, '06:00:00'::time without time zone), COALESCE(?, '23:00:00'::time without time zone), COALESCE(?, 'ACTIVE'::character varying), COALESCE(?, now())) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM dark_store WHERE id = ?";
    private static final String SELECT_ALL = "SELECT * FROM dark_store ORDER BY id";
    private static final String UPDATE =
            "UPDATE dark_store SET "
            + "code = ?, "
            + "name = ?, "
            + "admin_id = ?, "
            + "address_line = ?, "
            + "city = ?, "
            + "latitude = ?, "
            + "longitude = ?, "
            + "service_radius_km = COALESCE(?, service_radius_km), "
            + "contact_phone = ?, "
            + "opens_at = COALESCE(?, opens_at), "
            + "closes_at = COALESCE(?, closes_at), "
            + "status = COALESCE(?, status), "
            + "created_at = COALESCE(?, created_at)"
            + " WHERE id = ?";
    private static final String DELETE = "DELETE FROM dark_store WHERE id = ?";

    private final Connection connection;

    public JdbcDarkStoreDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public DarkStore insert(DarkStore e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getCode());
            ps.setObject(2, e.getName());
            ps.setObject(3, e.getAdminId());
            ps.setObject(4, e.getAddressLine());
            ps.setObject(5, e.getCity());
            ps.setObject(6, e.getLatitude());
            ps.setObject(7, e.getLongitude());
            ps.setObject(8, e.getServiceRadiusKm());
            ps.setObject(9, e.getContactPhone());
            ps.setObject(10, e.getOpensAt());
            ps.setObject(11, e.getClosesAt());
            ps.setObject(12, JdbcUtils.name(e.getStatus()));
            ps.setObject(13, e.getCreatedAt());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on dark_store: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<DarkStore> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new DarkStore())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on dark_store: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<DarkStore> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<DarkStore> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new DarkStore()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on dark_store: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(DarkStore e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getCode());
            ps.setObject(2, e.getName());
            ps.setObject(3, e.getAdminId());
            ps.setObject(4, e.getAddressLine());
            ps.setObject(5, e.getCity());
            ps.setObject(6, e.getLatitude());
            ps.setObject(7, e.getLongitude());
            ps.setObject(8, e.getServiceRadiusKm());
            ps.setObject(9, e.getContactPhone());
            ps.setObject(10, e.getOpensAt());
            ps.setObject(11, e.getClosesAt());
            ps.setObject(12, JdbcUtils.name(e.getStatus()));
            ps.setObject(13, e.getCreatedAt());
            ps.setObject(14, e.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on dark_store: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on dark_store: " + ex.getMessage(), ex);
        }
    }

    private static DarkStore fill(ResultSet rs, DarkStore e) throws SQLException {
        e.setId(rs.getObject("id", Long.class));
        e.setCode(rs.getString("code"));
        e.setName(rs.getString("name"));
        e.setAdminId(rs.getObject("admin_id", Long.class));
        e.setAddressLine(rs.getString("address_line"));
        e.setCity(rs.getString("city"));
        e.setLatitude(rs.getObject("latitude", BigDecimal.class));
        e.setLongitude(rs.getObject("longitude", BigDecimal.class));
        e.setServiceRadiusKm(rs.getObject("service_radius_km", BigDecimal.class));
        e.setContactPhone(rs.getString("contact_phone"));
        e.setOpensAt(rs.getObject("opens_at", LocalTime.class));
        e.setClosesAt(rs.getObject("closes_at", LocalTime.class));
        e.setStatus(JdbcUtils.toEnum(DarkStoreStatus.class, rs.getString("status")));
        e.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        return e;
    }
}
