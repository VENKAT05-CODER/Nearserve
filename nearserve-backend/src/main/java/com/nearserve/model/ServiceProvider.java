package com.nearserve.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "service_providers")
public class ServiceProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private String serviceType;
    private String experience;
    private Double rating;
    private String location;
    private Boolean available;
}
