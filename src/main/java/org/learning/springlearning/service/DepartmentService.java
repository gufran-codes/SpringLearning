package org.learning.springlearning.service;

import org.learning.springlearning.dto.DepartmentDTO;

import java.util.List;

public interface DepartmentService {
    DepartmentDTO create(DepartmentDTO dto);
    DepartmentDTO getById(int id);
    List<DepartmentDTO> getAll();
    DepartmentDTO update(DepartmentDTO dto);
    void deleteById(int id);
}
