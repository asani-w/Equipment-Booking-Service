package com.example.equipment_booking_service.service;

import com.example.equipment_booking_service.entity.BookingEntity;
import com.example.equipment_booking_service.entity.BookingEntity.BookingStatus;
import com.example.equipment_booking_service.repository.BookingRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;
    }
    
    //GET
    public List<BookingEntity>findAllBooks(){
        return bookingRepository.findAll();
    }
    public Optional<BookingEntity> findBooksById(Long id){
        return bookingRepository.findById(id);
    }
    public List<BookingEntity>findByDateTimeCreated(LocalDateTime dateCreated){
        return bookingRepository.findByDateCreated(dateCreated);
    }
    public List<BookingEntity>findByDateTimeExpired(LocalDateTime dateExpired){
        return bookingRepository.findByDateExpired(dateExpired);
    } 
    public List<BookingEntity>findByStaffId(Long staffId){
        return bookingRepository.findByStaffId(staffId);
    }
    public List<BookingEntity>findByEquipmentId(Long equipmentId){
        return bookingRepository.findByEquipmentId(equipmentId);
    }
    public List<BookingEntity>findByBookingStatus(BookingStatus bookingStatus){
        return bookingRepository.findByBookingStatus(bookingStatus);
    }

    //POST
    public String createBooking(BookingEntity bookingRecord){
        bookingRecord.setBookingStatus(BookingStatus.PENDING);
        bookingRecord.setDateCreated(LocalDateTime.now());
        bookingRecord.setDateExpired(LocalDateTime.now().plusDays(3));
        //going to add the max for each staff to 2 books
        //going to add logic checks to make sure the book Booking being created 
        //is actually valid
        bookingRepository.save(bookingRecord);
        return("Book has been successfuly created");
    }

    //PUT
    public String updateBooking(Long id, BookingEntity bookingRecord){
        Optional<BookingEntity> existingRecord = findBooksById(id);
        if(existingRecord.isEmpty() == true){
            return("Booking does not exist");
            //going to add a throwing error here to escape
        }
        BookingEntity actualExistingRecord = existingRecord.get();

        actualExistingRecord.setBookingStatus(bookingRecord.getBookingStatus());

        bookingRepository.save(actualExistingRecord);
        return("Book hsa been sueccessfully updated");
    }

    //DELETE
    public String deleteBooking(Long id,BookingEntity bookingRecord){
        Optional<BookingEntity> existingRecord = findBooksById(id);
        if(existingRecord.isEmpty() == true){
            return("Booking Record does not exist");
            //going to add a throwing error here to escape
        }
        //will add checks to make sure it can be deleted
        bookingRepository.delete(bookingRecord);
        return("Book hsa been sueccessfully updated");
    }
}
