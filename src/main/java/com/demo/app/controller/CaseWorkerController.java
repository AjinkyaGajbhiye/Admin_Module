package com.demo.app.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.app.dto.CaseWorkerRequestDto;
import com.demo.app.dto.CaseWorkerResponseDto;
import com.demo.app.service.CaseWorkerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/caseworker")
public class CaseWorkerController {

    private final CaseWorkerService service;

 // ***********************PostMapping**************************	    
    
    @PostMapping
    public ResponseEntity<CaseWorkerResponseDto> create(
            @Valid @RequestBody CaseWorkerRequestDto dto) {

    	return new ResponseEntity<>(service.createCaseWorker(dto), HttpStatus.CREATED);
    }
    
  //***********************GetMapping****************************    
    
    @GetMapping
    public ResponseEntity<List<CaseWorkerResponseDto>> getAll() {
    	return ResponseEntity.ok(service.getAll());
    }
    
  //***********************GetMapping****************************
    
    @GetMapping("/{id}")
    public ResponseEntity<CaseWorkerResponseDto> getById(@PathVariable int id) {
    	return ResponseEntity.ok(service.getById(id));
    }
    
  //***********************PutMapping****************************
    
    @PutMapping("/{id}")
    public ResponseEntity<CaseWorkerResponseDto> update(
    		@PathVariable int id, @Valid @RequestBody CaseWorkerRequestDto dto) {
    	return ResponseEntity.ok(service.updateCaseWorker(id,dto));
    }
  
   //***********************PatchMapping****************************   
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable int id, @RequestParam String status) {

        service.updateStatus(id, status);
        return ResponseEntity.ok().build();
    }
    
    //***********************DeleteMapping****************************  
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    
}
