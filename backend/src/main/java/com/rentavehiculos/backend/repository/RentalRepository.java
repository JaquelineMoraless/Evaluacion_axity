package com.rentavehiculos.backend.repository;

import com.rentavehiculos.backend.entity.Rental;
import com.rentavehiculos.backend.entity.RentalStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Integer> {
    List<Rental> findByStatus(RentalStatus status);
    long countByStatus(RentalStatus status);
    boolean existsByVehicleId(Integer vehicleId);
}