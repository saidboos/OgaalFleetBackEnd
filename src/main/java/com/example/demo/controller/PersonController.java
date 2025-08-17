package com.example.demo.controller;


import com.example.demo.Person;
import com.example.demo.PersonRepo;
import com.example.demo.response.CommonRes;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PersonController {

    private final PersonRepo personRepo;

    @PostMapping("/add-one")
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        var response = personRepo.save(person);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/add-all")
    public ResponseEntity<List<Person>> addAll(@RequestBody List<Person> all) {
        return ResponseEntity.ok(personRepo.saveAll(all));
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<Person>> getAll() {
        return ResponseEntity.ok(personRepo.findAll());
    }

    @GetMapping("/get-one-by-id/{id}")
    public Person getById(@PathVariable Long id) {
        return personRepo.findById(id).orElse(null);
    }

    @PutMapping("/update-one-by-id/{id}")
    public ResponseEntity<Person> updatePerson(@PathVariable Long id, @RequestBody Person person) {
        var existingPerson = personRepo.findById(id).orElse(null);
        if (existingPerson != null) {
            if (person.getName() != null)
                existingPerson.setName(person.getName());
            if (person.getEmail() != null)
                existingPerson.setEmail(person.getEmail());

            String b = "";
            return ResponseEntity.ok(personRepo.save(existingPerson));
        } else {
            return null;
        }
    }

    @DeleteMapping("/delete-one-by-id/{id}")
    public ResponseEntity<CommonRes> deletePerson(@PathVariable Long id){
        var deletingPerson = personRepo.findById(id).orElse(null);
        if (deletingPerson != null){
            personRepo.delete(deletingPerson);
            return ResponseEntity.ok(new CommonRes(200, deletingPerson.getName()+ "  has been deleted"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new CommonRes(401, "Person not found"));
        }
    }

    @GetMapping("/get-min")
    public ResponseEntity<CommonRes> getMin(){
        return ResponseEntity.ok(new CommonRes(200, personRepo.getMinMark().toString()));
    }

    @GetMapping("/get-max")
    public ResponseEntity<CommonRes> getMaxMark(){
        return ResponseEntity.ok(new CommonRes(200, personRepo.getMaxMark().toString()));
    }


    @GetMapping("/sort")
    public ResponseEntity<List<Person>> sort(@RequestParam String sortBy, @RequestParam String sortOrder){
        var sort = sortOrder.equals("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        return ResponseEntity.ok(personRepo.findAll(Sort.by(sort, sortBy)));
    }
}
