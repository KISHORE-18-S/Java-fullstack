package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Modal.Club;
import com.example.demo.Services.ClubService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class ClubController {

    private final ClubService clubService;

    public ClubController(ClubService clubService) {
        this.clubService = clubService;
    }

    @GetMapping("/clubs")
    public ResponseEntity<List<Club>> getAllClubs(@RequestParam(required = false) String name,
                                                  @RequestParam(required = false) String category) {
        return ResponseEntity.ok(clubService.searchClubs(name, category));
    }

    @GetMapping("/clubs/{id}")
    public ResponseEntity<Club> getClubById(@PathVariable Long id) {
        return clubService.getClubById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/clubs")
    public ResponseEntity<?> addClub(@RequestBody Club club) {
        if (club.getName() == null || club.getName().isBlank()) {
            return ResponseEntity.badRequest().body("Club name is required");
        }
        if (clubService.nameExists(club.getName().trim())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Club name already exists");
        }
        club.setName(club.getName().trim());
        return ResponseEntity.status(HttpStatus.CREATED).body(clubService.addClub(club));
    }

    @PutMapping("/clubs/{id}")
    public ResponseEntity<?> updateClub(@PathVariable Long id, @RequestBody Club club) {
        if (club.getName() == null || club.getName().isBlank()) {
            return ResponseEntity.badRequest().body("Club name is required");
        }
        if (clubService.nameTakenByOther(club.getName().trim(), id)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Club name already exists");
        }
        club.setName(club.getName().trim());
        return clubService.updateClub(id, club)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/clubs/{id}")
    public ResponseEntity<String> deleteClub(@PathVariable Long id) {
        if (clubService.deleteClub(id)) {
            return ResponseEntity.ok("Club deleted");
        }
        return ResponseEntity.notFound().build();
    }
}
