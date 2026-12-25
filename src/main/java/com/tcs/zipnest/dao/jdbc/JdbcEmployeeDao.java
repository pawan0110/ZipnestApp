package com.tcs.zipnest.dao.jdbc;

import com.tcs.zipnest.dao.EmployeeDao;
import com.tcs.zipnest.entity.Employee;
import com.tcs.zipnest.enums.EmployeeApprovalStatus;
import com.tcs.zipnest.enums.EmployeeRole;
import com.tcs.zipnest.exception.DaoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcEmployeeDao implements EmployeeDao {

    private static final String INSERT =
            "INSERT INTO employee (user_id, employee_code, role, dark_store_id, approval_status, approved_by, approved_at, reject_reason) "
            + "VALUES (?, ?, ?, ?, COALESCE(?, 'PENDING'::character varying), ?, ?, ?) RETURNING *";
    private static final String SELECT_BY_ID = "SELECT * FROM employee WHERE user_id = ?";
    private static final String SELECT_ALL = "SELECT * FROM employee ORDER BY user_id";
    private static final String UPDATE =
            "UPDATE employee SET "
            + "employee_code = ?, "
            + "role = ?, "
            + "dark_store_id = ?, "
            + "approval_status = COALESCE(?, approval_status), "
            + "approved_by = ?, "
            + "approved_at = ?, "
            + "reject_reason = ?"
            + " WHERE user_id = ?";
    private static final String DELETE = "DELETE FROM employee WHERE user_id = ?";

    private final Connection connection;

    public JdbcEmployeeDao(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Employee insert(Employee e) {
        try (PreparedStatement ps = connection.prepareStatement(INSERT)) {
            ps.setObject(1, e.getUserId());
            ps.setObject(2, e.getEmployeeCode());
            ps.setObject(3, JdbcUtils.name(e.getRole()));
            ps.setObject(4, e.getDarkStoreId());
            ps.setObject(5, JdbcUtils.name(e.getApprovalStatus()));
            ps.setObject(6, e.getApprovedBy());
            ps.setObject(7, e.getApprovedAt());
            ps.setObject(8, e.getRejectReason());
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                fill(rs, e);
                return e;
            }
        } catch (SQLException ex) {
            throw new DaoException("Insert failed on employee: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Employee> findById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(fill(rs, new Employee())) : Optional.empty();
            }
        } catch (SQLException ex) {
            throw new DaoException("Find failed on employee: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Employee> findAll() {
        try (PreparedStatement ps = connection.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Employee> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(fill(rs, new Employee()));
            }
            return rows;
        } catch (SQLException ex) {
            throw new DaoException("Find all failed on employee: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean update(Employee e) {
        try (PreparedStatement ps = connection.prepareStatement(UPDATE)) {
            ps.setObject(1, e.getEmployeeCode());
            ps.setObject(2, JdbcUtils.name(e.getRole()));
            ps.setObject(3, e.getDarkStoreId());
            ps.setObject(4, JdbcUtils.name(e.getApprovalStatus()));
            ps.setObject(5, e.getApprovedBy());
            ps.setObject(6, e.getApprovedAt());
            ps.setObject(7, e.getRejectReason());
            ps.setObject(8, e.getUserId());
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Update failed on employee: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (PreparedStatement ps = connection.prepareStatement(DELETE)) {
            ps.setObject(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            throw new DaoException("Delete failed on employee: " + ex.getMessage(), ex);
        }
    }

    private static Employee fill(ResultSet rs, Employee e) throws SQLException {
        e.setUserId(rs.getObject("user_id", Long.class));
        e.setEmployeeCode(rs.getString("employee_code"));
        e.setRole(JdbcUtils.toEnum(EmployeeRole.class, rs.getString("role")));
        e.setDarkStoreId(rs.getObject("dark_store_id", Long.class));
        e.setApprovalStatus(JdbcUtils.toEnum(EmployeeApprovalStatus.class, rs.getString("approval_status")));
        e.setApprovedBy(rs.getObject("approved_by", Long.class));
        e.setApprovedAt(rs.getObject("approved_at", OffsetDateTime.class));
        e.setRejectReason(rs.getString("reject_reason"));
        return e;
    }
}
