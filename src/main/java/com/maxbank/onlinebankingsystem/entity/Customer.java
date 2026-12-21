package com.maxbank.onlinebankingsystem.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Entity
@Table(
        name = "customers",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_email",
                        columnNames = "email"
                )
        }
)
public class Customer {
    @Id //marks the field as the primary key of the entity
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false,length = 100)
    private String fullName;

    @Setter
    @Column(nullable = false,length = 150,unique = true)
    private String email;

    @Setter
    @Column(length = 10)
    private String phone;

    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;

    public Customer(){

    }
    @PrePersist
    protected void onCreate(){
        createdAt = LocalDateTime.now();
    }

}
