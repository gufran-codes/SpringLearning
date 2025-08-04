package org.learning.springlearning.service;

import org.learning.springlearning.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {
    EmployeeDTO create(EmployeeDTO dto);
    List<EmployeeDTO> getAll();
    EmployeeDTO getById(Long id);
    EmployeeDTO update(Long id, EmployeeDTO dto);
    String delete(Long id);
}
