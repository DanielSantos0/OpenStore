package com.ecommerce.OpenStore.controller;

import com.ecommerce.OpenStore.model.Category;
import com.ecommerce.OpenStore.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@CrossOrigin("*")
public class CategoryController {

    @Autowired
    public CategoryRepository repository;

    @GetMapping
    public ResponseEntity<List<Category>> getAll(){
        return ResponseEntity.ok(repository.findAll());
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<Category> getById(@PathVariable long id){
//        return repository.findById(id).map(resp -> ResponseEntity.ok(resp))
//                .orElse(ResponseEntity.notFound().build());
//    }

    @GetMapping("/{name}")
    public ResponseEntity<List<Category>> getByName(@PathVariable String name) {
        return ResponseEntity.ok(repository.findAllByName(name));
    }


    @PostMapping("/id")
    public ResponseEntity<Category> post(@RequestBody Category category){
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(category));
    }

    @PutMapping
    public ResponseEntity<Category> put(@RequestBody Category category){
        return ResponseEntity.status(HttpStatus.OK).body(repository.save(category));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id){
        repository.deleteById(id);
    }



}
