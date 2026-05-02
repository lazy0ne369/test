package com.klef.fsad.exam.controller;
import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {
    @Autowired
    private BookingService service;

    @PostMapping("/add")
    public String add(@RequestBody Booking booking) {
        return service.addBooking(booking);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        return service.deleteBooking(id);
    }
}