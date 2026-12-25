package com.tcs.zipnest.dao;

import com.tcs.zipnest.entity.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeDao extends CrudDao<Employee, Long> {
    /** Create */
    @Override
    Employee insert(Employee entity);

    /** Read one */
    @Override
    Optional<Employee> findById(Long id);

    /** Read all */
    @Override
    List<Employee> findAll();

    /** Update */
    @Override
    boolean update(Employee entity);

    /** Delete */
    @Override
    boolean deleteById(Long id);
}
