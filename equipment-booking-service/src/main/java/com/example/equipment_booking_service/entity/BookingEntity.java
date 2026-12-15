package com.example.equipment_booking_service.entity;

import java.time.LocalDateTime;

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
@Table(name = "booking")
public class BookingEntity{
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Schema(accessMode = Schema.AccessMode.READ_ONLY)
private Long id;
@Schema(accessMode = Schema.AccessMode.READ_ONLY)
LocalDateTime dateCreated;
@Schema(accessMode = Schema.AccessMode.READ_ONLY)
LocalDateTime dateExpired;


public enum BookingStatus {
    PENDING,
    APPROVED,
    REJECTED,
    CANCELLED,
    RETURNED,
    UNRETURNED,
    PENDING_RETURN
}
@NotNull
@Enumerated(EnumType.STRING)
BookingStatus bookingStatus;
private Long staffId;
private Long equipmentId;

public Long getId() {return id;}
public LocalDateTime getDateCreated() {return dateCreated;}
public void setDateCreated(LocalDateTime dateCreated) {this.dateCreated = dateCreated;}
public LocalDateTime getDateExpired() {return dateExpired;}
public void setDateExpired(LocalDateTime dateExpired) {this.dateExpired = dateExpired;}
public BookingStatus getBookingStatus() {return bookingStatus;}
public void setBookingStatus(BookingStatus bookingStatus) {this.bookingStatus = bookingStatus;}
public Long getStaffId() {return staffId;}
public void setStaffId(Long staffId) {this.staffId=staffId;}
public Long getEquipmentId() {return equipmentId;}
public void setEquipmentId(Long equipmentId) {this.equipmentId=equipmentId;}

}