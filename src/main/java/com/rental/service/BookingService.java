package com.rental.service;

import com.rental.dao.BookingDao;
import com.rental.model.Booking;
import com.rental.model.Vehicle;
import com.rental.repository.BookingRepository;
import com.rental.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private BookingDao bookingDao;

    public List<Booking> getAllBookings() {
        List<Booking> bookings = bookingRepository.findAll();
        bookings.forEach(this::calculateTotalPrice);
        return bookings;
    }

    public Optional<Booking> getBookingById(Long id) {
        Optional<Booking> booking = bookingRepository.findById(id);
        booking.ifPresent(this::calculateTotalPrice);
        return booking;
    }

    public Booking createBooking(Booking booking) {
        Vehicle vehicle = vehicleRepository.findById(booking.getVehicle().getId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        if (!vehicle.getAvailable()) {
            throw new RuntimeException("Vehicle is not available for booking");
        }

        booking.setVehicle(vehicle);
        Booking savedBooking = bookingRepository.save(booking);
        calculateTotalPrice(savedBooking);
        return savedBooking;
    }

    public List<Booking> getBookingsByVehicle(Long vehicleId) {
        List<Booking> bookings = bookingDao.findBookingsByVehicle(vehicleId);
        bookings.forEach(this::calculateTotalPrice);
        return bookings;
    }

    private void calculateTotalPrice(Booking booking) {
        if (booking.getVehicle() != null && booking.getVehicle().getDailyRate() != null) {
            booking.setTotalPrice(booking.getVehicle().getDailyRate() * booking.getNumberOfDays());
        }
    }
}
