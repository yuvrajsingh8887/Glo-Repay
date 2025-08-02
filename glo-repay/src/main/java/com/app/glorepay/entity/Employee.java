package com.app.glorepay.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "employee")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Transient
    private final Integer maxLimit = 5000;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<PublicTransport> publicTransports;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<PrivateTransport> privateTransports;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Food> foods;
}
