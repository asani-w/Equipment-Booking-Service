package com.example.equipment_booking_service.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "staff")
public class StaffEntity {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String name;
private String email;
enum Role {
    ADMIN,
    USER
}
@Enumerated(EnumType.STRING)
@NotNull
Role role;
enum Status {
    ACTIVE,
    INACTIVE
}
@Enumerated(EnumType.STRING)
@NotNull
Status status;
enum  Department {
    IT,
    HR
}
@Enumerated(EnumType.STRING)
@NotNull
Department department;
LocalDateTime dateEmployed;

public Long getId() {return id;}
public String getName() {return name;}
public void setName(String name) {this.name = name;}
public String getEmail() {return email;}
public void setEmail(String email) {this.email = email;}
public Role getRole() {return role;}
public void setRole(Role role) {this.role = role;}
public Status getStatus() {return status;}
public void setStatus(Status status) {this.status = status;}
public Department getDepartment() {return department;}
public void setDepartment(Department department) {this.department = department;}
public LocalDateTime getDateEmployed() {return dateEmployed;}
public void setDateEmployed(LocalDateTime dateEmployed) {this.dateEmployed = dateEmployed;}


}