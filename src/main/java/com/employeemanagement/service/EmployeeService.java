package com.employeemanagement.service;

import com.employeemanagement.entity.Employee;
import com.employeemanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Optional<Employee> updateEmployee(Long empId, Employee employeeDetails) {
        Optional<Employee> employee = employeeRepository.findById(empId);
        if (employee.isPresent()) {
            Employee emp = employee.get();
            emp.setEmpName(employeeDetails.getEmpName());
            emp.setEmail(employeeDetails.getEmail());
            emp.setCity(employeeDetails.getCity());
            emp.setSalary(employeeDetails.getSalary());
            emp.setDeptId(employeeDetails.getDeptId());
            return Optional.of(employeeRepository.save(emp));
        }
        return Optional.empty();
    }

    public boolean deleteEmployee(Long empId) {
        if (employeeRepository.existsById(empId)) {
            employeeRepository.deleteById(empId);
            return true;
        }
        return false;
    }

    public List<Employee> getHighPaidEmployees() {
        return employeeRepository.getHighPaidEmployees();
    }
}
