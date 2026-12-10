package com.example.demo.Modal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "club")
public class Club {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;
    private String category;

    @Column(length = 1000)


    private String contactEmail;


    public Club() {
    }

    public Club(String name, String category,
                 String contactEmail) {
        this.name = name;
        this.category = category;
        this.contactEmail = contactEmail;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getContactEmail() {
        return contactEmail;
    }
    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }
   
    @Override
    public String toString() {
        return "Club [id=" + id + ", name=" + name + ", category=" + category
                + " contactEmail=" + contactEmail + "]";
    }
}
