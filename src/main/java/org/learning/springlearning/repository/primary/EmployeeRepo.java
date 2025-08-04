package org.learning.springlearning.repository.primary;
import org.learning.springlearning.model.primary.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee,Integer> {



}
