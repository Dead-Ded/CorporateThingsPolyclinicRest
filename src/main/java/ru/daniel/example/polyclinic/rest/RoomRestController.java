package ru.daniel.example.polyclinic.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.daniel.example.polyclinic.model.Room;
import ru.daniel.example.polyclinic.service.RoomService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomRestController {

    private final RoomService roomService;

    public RoomRestController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<Room> list() {
        return roomService.findAll();
    }

    @GetMapping("/{id}")
    public Room one(@PathVariable Long id) {
        return roomService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Room> create(@RequestBody Room room) {
        room.setId(null);
        roomService.save(room);
        return ResponseEntity.created(URI.create("/api/rooms/" + room.getId())).body(room);
    }

    @PutMapping("/{id}")
    public Room update(@PathVariable Long id, @RequestBody Room room) {
        roomService.findById(id);
        room.setId(id);
        roomService.save(room);
        return room;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        roomService.findById(id);
        roomService.delete(id);
        return ResponseEntity.noContent().build();
    }
}