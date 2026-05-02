package com.example.genesisresources.dto;

public class CreateUserRequest {
    private String name;
    private String surname;
    private String personID;

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getPersonID() { return personID; }

    public void setName(String name) { this.name = name; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setPersonID(String personID) { this.personID = personID; }
}