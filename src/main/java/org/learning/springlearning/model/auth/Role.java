package org.learning.springlearning.model.auth;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity


public class Role {
    @Id
    private Long id;
    private String name;

    public String getName(){
        return name;
    }
}
