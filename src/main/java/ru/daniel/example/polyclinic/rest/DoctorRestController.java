package ru.daniel.example.polyclinic.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.daniel.example.polyclinic.model.Doctor;
import ru.daniel.example.polyclinic.service.DoctorService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorRestController {

    private final DoctorService doctorService;

    public DoctorRestController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<Doctor> list() {
        return doctorService.findAll();
    }

    @GetMapping("/{id}")
    public Doctor one(@PathVariable Long id) {
        return doctorService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Doctor> create(@RequestBody Doctor doctor) {
        doctor.setId(null);
        doctorService.save(doctor);
        return ResponseEntity.created(URI.create("/api/doctors/" + doctor.getId())).body(doctor);
    }

    @PutMapping("/{id}")
    public Doctor update(@PathVariable Long id, @RequestBody Doctor doctor) {
        doctorService.findById(id);
        doctor.setId(id);
        doctorService.save(doctor);
        return doctor;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        doctorService.findById(id);
        doctorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}