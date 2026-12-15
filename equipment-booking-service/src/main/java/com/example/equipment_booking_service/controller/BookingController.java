package com.example.equipment_booking_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.equipment_booking_service.entity.BookingEntity;
import com.example.equipment_booking_service.entity.BookingEntity.BookingStatus;
import com.example.equipment_booking_service.service.BookingService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api/booking")
public class BookingController {

    private BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }

    //getters
    @GetMapping("/")
    public List<BookingEntity> getAllBookings() {
        return bookingService.findAllBooks();
    }
    @GetMapping("/id/{id}")
    public Optional<BookingEntity> getBookingById(@RequestParam Long id){
        return bookingService.findBooksById(id);
    }
    @GetMapping("/dateTimeCreated/{dateTimeCreated}")
    public List<BookingEntity> getBookingByDateTimeCreated(@RequestParam LocalDateTime dateTimeCreated) {
        return bookingService.findByDateTimeCreated(dateTimeCreated);
    }
    @GetMapping("/dateTimeExpired/{dateTimeExpired}")
    public List<BookingEntity> getBookingByDateTimeExpired(@RequestParam LocalDateTime dateTimeExpired) {
        return bookingService.findByDateTimeExpired(dateTimeExpired);
    }
    @GetMapping("/bookingStatus/{status}")
    public List<BookingEntity>getBookingByBookingStatus(@RequestParam BookingStatus status ) {
        return bookingService.findByBookingStatus(status);
    }
    @GetMapping("/staffId/{id}")
    public List<BookingEntity> getBookingByStaffId(@RequestParam Long id) {
        return bookingService.findByStaffId(id);
    }
    @GetMapping("/equipmentId/{id}")
    public List<BookingEntity>getBookingByEquipmentId(@RequestParam Long id){
        return bookingService.findByEquipmentId(id);
    }
    
    //Create
    @PostMapping() // gonna change this to a Patch mapping
    public ResponseEntity<String> createBooking(@RequestBody BookingEntity booking) {
        String message = bookingService.createBooking(booking);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }
    //Update
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateBooking(@PathVariable Long id,@RequestBody BookingEntity entity) {
        String message = bookingService.updateBooking(id, entity);
        return ResponseEntity.status(HttpStatus.OK).body(message);
    }
    //Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBooking(@PathVariable Long id,@RequestBody BookingEntity entity) {
        String message = bookingService.deleteBooking(id, entity);
        return ResponseEntity.status(HttpStatus.OK).body(message);
    }

    
    
    
}
