package com.example.equipment_booking_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.equipment_booking_service.entity.StaffEntity;

public interface StaffRepository extends JpaRepository<StaffEntity, Long> {
    
}
