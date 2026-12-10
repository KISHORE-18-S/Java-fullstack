package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Modal.Club;

public interface ClubRepository extends JpaRepository<Club, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    List<Club> findByNameContainingIgnoreCase(String name);

    List<Club> findByCategoryIgnoreCase(String category);

    List<Club> findByNameContainingIgnoreCaseAndCategoryIgnoreCase(String name, String category);
}
