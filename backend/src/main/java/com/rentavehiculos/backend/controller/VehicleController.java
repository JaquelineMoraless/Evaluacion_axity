
package com.rentavehiculos.backend.controller;

import com.rentavehiculos.backend.dto.VehicleRequest;
import com.rentavehiculos.backend.entity.Category;
import com.rentavehiculos.backend.entity.Vehicle;
import com.rentavehiculos.backend.repository.CategoryRepository;
import com.rentavehiculos.backend.repository.RentalRepository;
import com.rentavehiculos.backend.repository.VehicleRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleRepository vehicleRepository;
    private final CategoryRepository categoryRepository;
    private final RentalRepository rentalRepository;

    public VehicleController(
            VehicleRepository vehicleRepository,
            CategoryRepository categoryRepository,
            RentalRepository rentalRepository) {

        this.vehicleRepository = vehicleRepository;
        this.categoryRepository = categoryRepository;
        this.rentalRepository = rentalRepository;
    }

    // Consultar todos los vehículos
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Registrar un vehículo
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicle createVehicle(@RequestBody VehicleRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró la categoría"));

        if (vehicleRepository.existsByLicensePlate(request.getLicensePlate())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "La placa ya está registrada");
        }

        Vehicle vehicle = new Vehicle();
        vehicle.setCategory(category);
        updateVehicleData(vehicle, request);

        return vehicleRepository.save(vehicle);
    }

    // Actualizar un vehículo
    @PutMapping("/{id}")
    public Vehicle updateVehicle(
            @PathVariable Integer id,
            @RequestBody VehicleRequest request) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró el vehículo"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró la categoría"));

        if (vehicleRepository.existsByLicensePlateAndIdNot(
                request.getLicensePlate(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "La placa ya está registrada");
        }

        vehicle.setCategory(category);
        updateVehicleData(vehicle, request);

        return vehicleRepository.save(vehicle);
    }

    // Eliminar un vehículo si no tiene rentas asociadas
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVehicle(@PathVariable Integer id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró el vehículo"));

        if (rentalRepository.existsByVehicleId(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "No se puede eliminar un vehículo que tiene rentas asociadas");
        }

        vehicleRepository.delete(vehicle);
    }

    // Actualiza los datos comunes del vehículo
    private void updateVehicleData(Vehicle vehicle, VehicleRequest request) {
        vehicle.setBrand(request.getBrand());
        vehicle.setModel(request.getModel());
        vehicle.setYear(request.getYear());
        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setColor(request.getColor());
        vehicle.setDailyRate(request.getDailyRate());
        vehicle.setHasMechanicalIssues(
                request.getHasMechanicalIssues() != null
                        ? request.getHasMechanicalIssues()
                        : false
        );
        vehicle.setNotes(request.getNotes());
    }
}
