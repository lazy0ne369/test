package com.klef.fsad.exam.service;
import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
    @Autowired
    private BookingRepository repository;

    public String addBooking(Booking booking) {
        repository.save(booking);
        return "Booking Added Successfully!";
    }

    public String deleteBooking(Long id) {
        if(repository.existsById(id)) {
            repository.deleteById(id);
            return "Booking Deleted Successfully!";
        }
        return "ID Not Found!";
    }
}