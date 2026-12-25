package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.CustomerDao;
import com.tcs.zipnest.entity.Customer;
import com.tcs.zipnest.enums.CustomerGender;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcCustomerDao implements CustomerDao {

    private static final String INSERT =
            "INSERT INTO customer (user_id, date_of_birth, gender, profile_photo_url) "
            + "VALUES (?, ?, ?, ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM customer WHERE user_id = ?";
    private static final String SELECT_ALL = "SELECT * FROM customer ORDER BY user_id";
    private static final String UPDATE =
            "UPDATE customer SET "
            + "date_of_birth = ?, "
            + "gender = ?, "
            + "profile_photo_url = ?"
            + " WHERE user_id = ?";
    private static final String DELETE = "DELETE FROM customer WHERE user_id = ?";

    private final Connection connection;

    public JdbcCustomerDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Customer insert(Customer e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getUserId());
            ps.setObject(2, e.getDateOfBirth());
            ps.setObject(3, JdbcUtils.name(e.getGender()));
            ps.setObject(4, e.getProfilePhotoUrl());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on customer: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Customer> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Customer())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on customer: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Customer> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Customer> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Customer()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on customer: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Customer e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getDateOfBirth());
            ps.setObject(2, JdbcUtils.name(e.getGender()));
            ps.setObject(3, e.getProfilePhotoUrl());
            ps.setObject(4, e.getUserId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on customer: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on customer: " + ex.getMessage(), ex);
        }
    }

    private static Customer fill(ResultSet rs, Customer e) throws SQLException {
        e.setUserId(rs.getObject("user_id", Long.class));
        e.setDateOfBirth(rs.getObject("date_of_birth", LocalDate.class));
        e.setGender(JdbcUtils.toEnum(CustomerGender.class, rs.getString("gender")));
        e.setProfilePhotoUrl(rs.getString("profile_photo_url"));
        return e;
    }
}
