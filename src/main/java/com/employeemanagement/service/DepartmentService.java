package com.employeemanagement.service;

import com.employeemanagement.entity.Department;
import com.employeemanagement.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public Optional<Department> updateDepartment(Long deptId, Department departmentDetails) {
        Optional<Department> department = departmentRepository.findById(deptId);
        if (department.isPresent()) {
            Department dept = department.get();
            dept.setDeptName(departmentDetails.getDeptName());
            return Optional.of(departmentRepository.save(dept));
        }
        return Optional.empty();
    }

    public boolean deleteDepartment(Long deptId) {
        if (departmentRepository.existsById(deptId)) {
            departmentRepository.deleteById(deptId);
            return true;
        }
        return false;
    }
}
