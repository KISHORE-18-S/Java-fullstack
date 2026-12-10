package com.example.demo.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Modal.Club;
import com.example.demo.Repository.ClubRepository;

@Service
public class ClubService {

    private final ClubRepository clubRepo;

    public ClubService(ClubRepository clubRepo) {
        this.clubRepo = clubRepo;
    }

    public List<Club> getAllClubs() {
        return clubRepo.findAll();
    }

    // Optional filters: name (partial match) and category (exact, ignore case)
    public List<Club> searchClubs(String name, String category) {
        boolean hasName = name != null && !name.isBlank();
        boolean hasCategory = category != null && !category.isBlank();

        if (hasName && hasCategory) {
            return clubRepo.findByNameContainingIgnoreCaseAndCategoryIgnoreCase(name.trim(), category.trim());
        }
        if (hasName) {
            return clubRepo.findByNameContainingIgnoreCase(name.trim());
        }
        if (hasCategory) {
            return clubRepo.findByCategoryIgnoreCase(category.trim());
        }
        return clubRepo.findAll();
    }

    public Optional<Club> getClubById(Long id) {
        return clubRepo.findById(id);
    }

    public boolean nameExists(String name) {
        return clubRepo.existsByNameIgnoreCase(name);
    }

    public boolean nameTakenByOther(String name, Long id) {
        return clubRepo.existsByNameIgnoreCaseAndIdNot(name, id);
    }

    public Club addClub(Club club) {
        return clubRepo.save(club);
    }

    public Optional<Club> updateClub(Long id, Club newData) {
        return clubRepo.findById(id).map(existing -> {
            existing.setName(newData.getName());
            existing.setCategory(newData.getCategory());
           
            existing.setContactEmail(newData.getContactEmail());

            return clubRepo.save(existing);
        });
    }

    public boolean deleteClub(Long id) {
        if (!clubRepo.existsById(id)) {
            return false;
        }
        clubRepo.deleteById(id);
        return true;
    }
}
