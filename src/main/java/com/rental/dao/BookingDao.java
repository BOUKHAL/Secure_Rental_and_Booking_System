package com.rental.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.rental.model.Booking;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class BookingDao {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Booking> findBookingsByVehicle(Long vehicleId) {
        return entityManager
                .createQuery("SELECT b FROM Booking b WHERE b.vehicle.id = :vehicleId", Booking.class)
                .setParameter("vehicleId", vehicleId)
                .getResultList();
    }
}
