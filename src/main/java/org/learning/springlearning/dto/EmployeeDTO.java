package org.learning.springlearning.dto;

import lombok.*;



@Data
@AllArgsConstructor
@NoArgsConstructor


public class EmployeeDTO {


    private Long id;
    private String name;
    private String email;
    private int departmentId;

}
