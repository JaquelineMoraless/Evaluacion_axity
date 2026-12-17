
package com.rentavehiculos.backend.controller;

import com.rentavehiculos.backend.dto.RentalRequest;
import com.rentavehiculos.backend.entity.*;
import com.rentavehiculos.backend.repository.*;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalRepository rentalRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final EmployeeRepository employeeRepository;

    public RentalController(
            RentalRepository rentalRepository,
            CustomerRepository customerRepository,
            VehicleRepository vehicleRepository,
            EmployeeRepository employeeRepository) {

        this.rentalRepository = rentalRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.employeeRepository = employeeRepository;
    }

    // Consultar todas las rentas
    @GetMapping
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    // Consultar rentas activas
    @GetMapping("/active")
    public List<Rental> getActiveRentals() {
        return rentalRepository.findByStatus(RentalStatus.ACTIVA);
    }

    // Registrar una renta
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Rental createRental(
            @RequestBody RentalRequest request,
            Authentication authentication) {

        if (request.getStartDate() == null
                || request.getExpectedEndDate() == null
                || !request.getExpectedEndDate().isAfter(request.getStartDate())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha de devolución debe ser posterior a la fecha de inicio");
        }

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró el cliente"));

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró el vehículo"));

        if (vehicle.getStatus() != VehicleStatus.DISPONIBLE) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "El vehículo no está disponible");
        }

        if (Boolean.TRUE.equals(vehicle.getHasMechanicalIssues())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El vehículo tiene problemas mecánicos y no puede rentarse");
        }

        Employee employee = employeeRepository
                .findByUsername(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró el empleado"));

        long days = ChronoUnit.DAYS.between(
                request.getStartDate(), request.getExpectedEndDate());

        BigDecimal dailyRate = vehicle.getDailyRate();
        BigDecimal total = dailyRate.multiply(BigDecimal.valueOf(days));

        Rental rental = new Rental();
        rental.setCustomer(customer);
        rental.setVehicle(vehicle);
        rental.setEmployee(employee);
        rental.setStartDate(request.getStartDate());
        rental.setExpectedEndDate(request.getExpectedEndDate());
        rental.setDailyRateApplied(dailyRate);
        rental.setTotalCost(total);
        rental.setInitialVehicleStatus(vehicle.getStatus().name());
        rental.setStatus(RentalStatus.ACTIVA);
        rental.setNotes(request.getNotes());

        vehicle.setStatus(VehicleStatus.RENTADO);

        vehicleRepository.save(vehicle);
        return rentalRepository.save(rental);
    }

    // Registrar devolución
    @PutMapping("/{id}/return")
    public Rental returnVehicle(
            @PathVariable Integer id,
            @RequestParam(defaultValue = "false") boolean hasMechanicalIssues) {

        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró la renta"));

        if (rental.getStatus() != RentalStatus.ACTIVA) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "La renta ya no está activa");
        }

        Vehicle vehicle = rental.getVehicle();

        rental.setActualReturnDate(LocalDate.now());
        rental.setStatus(RentalStatus.FINALIZADA);

        vehicle.setHasMechanicalIssues(hasMechanicalIssues);

        if (hasMechanicalIssues) {
            vehicle.setStatus(VehicleStatus.MANTENIMIENTO);
            rental.setReturnVehicleStatus("MANTENIMIENTO");
        } else {
            vehicle.setStatus(VehicleStatus.DISPONIBLE);
            rental.setReturnVehicleStatus("DISPONIBLE");
        }

        vehicleRepository.save(vehicle);
        return rentalRepository.save(rental);
    }
}
