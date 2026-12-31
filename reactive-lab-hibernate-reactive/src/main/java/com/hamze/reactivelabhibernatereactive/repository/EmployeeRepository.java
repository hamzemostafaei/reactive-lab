package com.hamze.reactivelabhibernatereactive.repository;

import com.hamze.reactivelabhibernatereactive.model.Employee;
import org.springframework.data.r2dbc.repository.R2dbcRepository;

public interface EmployeeRepository extends R2dbcRepository<Employee, Long> {
}
