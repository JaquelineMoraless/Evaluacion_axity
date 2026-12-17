package com.rentavehiculos.backend.controller;

import com.rentavehiculos.backend.entity.RentalStatus;
import com.rentavehiculos.backend.entity.VehicleStatus;
import com.rentavehiculos.backend.repository.RentalRepository;
import com.rentavehiculos.backend.repository.VehicleRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final RentalRepository rentalRepository;
    private final VehicleRepository vehicleRepository;

    public ReportController(
            RentalRepository rentalRepository,
            VehicleRepository vehicleRepository) {

        this.rentalRepository = rentalRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @GetMapping("/summary")
    public Map<String, Long> getSummary() {

        Map<String, Long> report = new HashMap<>();

        report.put("totalRentals", rentalRepository.count());
        report.put("activeRentals",
                rentalRepository.countByStatus(RentalStatus.ACTIVA));
        report.put("finishedRentals",
                rentalRepository.countByStatus(RentalStatus.FINALIZADA));
        report.put("availableVehicles",
                (long) vehicleRepository.findByStatus(VehicleStatus.DISPONIBLE).size());
        report.put("rentedVehicles",
                (long) vehicleRepository.findByStatus(VehicleStatus.RENTADO).size());
        report.put("maintenanceVehicles",
                (long) vehicleRepository.findByStatus(VehicleStatus.MANTENIMIENTO).size());

        return report;
    }
}
