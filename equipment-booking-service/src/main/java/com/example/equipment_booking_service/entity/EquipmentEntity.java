package com.example.equipment_booking_service.entity;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;


@Entity
@Table(name = "Equipment")
public class EquipmentEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Schema(accessMode = Schema.AccessMode.READ_ONLY)
private Long id;
private int quantity;
private String name;
enum EquipmentStatus {
    AVAILABLE,
    UNAVAILABLE
}
enum EquipmentType {
    LAPTOP,
    PROJECTOR,
    CAMERA,
    SPEAKER
}
@NotNull
@Enumerated(EnumType.STRING)
EquipmentStatus equipmentStatus;
@NotNull
@Enumerated(EnumType.STRING)
EquipmentType equipmentType;

public Long getId() {return id;}
public int getQuantity() {return quantity;}
public void setQuantity(int quantity) {this.quantity = quantity;}
public String getName() {return name;}
public void setName(String name) {this.name = name;}
public EquipmentStatus getEquipmentStatus() {return equipmentStatus;}
public void setEquipmentStatus(EquipmentStatus equipmentStatus) {this.equipmentStatus = equipmentStatus;}
public EquipmentType getEquipmentType() {return equipmentType;}
public void setEquipmentType(EquipmentType equipmentType) {this.equipmentType = equipmentType;}

    
}
