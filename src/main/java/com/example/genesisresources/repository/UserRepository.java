package com.example.genesisresources.repository;

import com.example.genesisresources.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByPersonID(String personID);

    boolean existsByUuid(String uuid);
}