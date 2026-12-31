package com.hamze.reactivelabhibernatereactive.controller;

import com.hamze.reactivelabhibernatereactive.model.Employee;
import com.hamze.reactivelabhibernatereactive.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(value = "/reactive-lab")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping(path = "/get-employee",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<Employee> getEmployee(@RequestBody Employee employee) {
        return employeeService.getEmployee(employee);
    }

    /*@PostMapping(path = "/get-employee-by-id",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<Employee> getEmployee(@RequestBody Long employeeId) {
        return employeeService.getEmployeeById(employeeId);
    }*/

    @PostMapping(path = "/save-employee",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<Employee> saveEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }
}
