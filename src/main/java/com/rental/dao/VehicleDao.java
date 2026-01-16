package com.rental.dao;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.rental.model.Vehicle;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class VehicleDao {

    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Find the most expensive vehicle in the fleet using JPQL query
     * @return Optional containing the most expensive vehicle, or empty if no vehicles exist
     */
    public Optional<Vehicle> findMostExpensiveVehicle() {
        String jpql = "SELECT v FROM Vehicle v WHERE v.dailyRate = (SELECT MAX(v2.dailyRate) FROM Vehicle v2)";
        
        try {
            Vehicle vehicle = entityManager
                    .createQuery(jpql, Vehicle.class)
                    .getSingleResult();
            return Optional.of(vehicle);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
