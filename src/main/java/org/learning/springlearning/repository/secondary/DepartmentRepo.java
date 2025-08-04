package org.learning.springlearning.repository.secondary;
import org.learning.springlearning.model.secondary.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepo extends JpaRepository<Department,Integer> {

}
