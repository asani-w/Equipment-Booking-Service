package com.example.equipment_booking_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.equipment_booking_service.entity.BookingEntity;
import com.example.equipment_booking_service.entity.BookingEntity.BookingStatus;

import java.util.List;
import java.time.LocalDateTime;


public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
    public List<BookingEntity> findByDateCreated(LocalDateTime dateCreated);
    public List<BookingEntity> findByBookingStatus(BookingStatus bookingStatus);
    List<BookingEntity> findByDateExpired(LocalDateTime dateExpired);
    List<BookingEntity> findByStaffId(Long staffId);
    List<BookingEntity> findByEquipmentId(Long equipmentId);
    
}
