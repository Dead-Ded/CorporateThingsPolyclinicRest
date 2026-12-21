package ru.daniel.example.polyclinic.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.daniel.example.polyclinic.model.Patient;
import ru.daniel.example.polyclinic.service.PatientService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientRestController {

    private final PatientService patientService;

    public PatientRestController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public List<Patient> list() {
        return patientService.findAll();
    }

    @GetMapping("/{id}")
    public Patient one(@PathVariable Long id) {
        return patientService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Patient> create(@RequestBody Patient patient) {
        patient.setId(null);
        patientService.save(patient, doctorId(patient), roomId(patient));
        return ResponseEntity.created(URI.create("/api/patients/" + patient.getId())).body(patient);
    }

    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @RequestBody Patient patient) {
        patientService.findById(id);
        patient.setId(id);
        patientService.save(patient, doctorId(patient), roomId(patient));
        return patient;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        patientService.findById(id);
        patientService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // из вложенных объектов doctor и room берем только id
    private Long doctorId(Patient patient) {
        return patient.getDoctor() == null ? null : patient.getDoctor().getId();
    }

    private Long roomId(Patient patient) {
        return patient.getRoom() == null ? null : patient.getRoom().getId();
    }
}