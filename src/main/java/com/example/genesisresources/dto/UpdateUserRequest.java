package com.example.genesisresources.dto;

public class UpdateUserRequest {
    private Long id;
    private String name;
    private String surname;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSurname() { return surname; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setSurname(String surname) { this.surname = surname; }
}