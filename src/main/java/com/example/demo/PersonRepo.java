package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

public interface PersonRepo extends JpaRepository<Person,Long> {
    @Query("SELECT MIN(mark) FROM Person")
    Long getMinMark();

    @Query("SELECT MAX(mark) FROM Person")
    Long getMaxMark();
}
