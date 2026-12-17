package com.rentavehiculos.backend.repository;

import com.rentavehiculos.backend.entity.Vehicle;
import com.rentavehiculos.backend.entity.VehicleStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    List<Vehicle> findByStatus(VehicleStatus status);
    List<Vehicle> findByStatusAndHasMechanicalIssuesFalse(VehicleStatus status);
    boolean existsByLicensePlate(String licensePlate);
    boolean existsByLicensePlateAndIdNot(String licensePlate, Integer id);
}