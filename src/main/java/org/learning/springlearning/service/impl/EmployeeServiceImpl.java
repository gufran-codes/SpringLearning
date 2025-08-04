package org.learning.springlearning.service.impl;

import org.learning.springlearning.dto.EmployeeDTO;
import org.learning.springlearning.model.primary.Employee;
import org.learning.springlearning.repository.primary.EmployeeRepo;
import org.learning.springlearning.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepo employeeRepository;

    public EmployeeServiceImpl(EmployeeRepo employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public EmployeeDTO create(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartmentId(dto.getDepartmentId()); // ✅ Fixed

        Employee saved = employeeRepository.save(employee);
        return mapToDTO(saved);
    }

    @Override
    public List<EmployeeDTO> getAll() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO getById(Long id) {
        Employee employee = employeeRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        return mapToDTO(employee);
    }

    @Override
    public EmployeeDTO update(Long id, EmployeeDTO dto) {
        Employee employee = employeeRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartmentId(dto.getDepartmentId());

        Employee updated = employeeRepository.save(employee);
        return mapToDTO(updated);
    }

    @Override
    public String delete(Long id) {
        Employee employee = employeeRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employeeRepository.delete(employee);
        return "Employee deleted successfully";
    }

    // Mapping function
    private EmployeeDTO mapToDTO(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setDepartmentId(employee.getDepartmentId());
        return dto;
    }
}
