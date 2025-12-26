package com.demo.app.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.app.dto.PlanDto;
import com.demo.app.service.PlanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/plans")
public class PlanController {
    
	   private final PlanService service;

//^^^^^^^^^^^^^^^^^^^^^^^^PostMapping^^^^^^^^^^^^^^^^^^^^^^^^^^^	   
	   @PostMapping
	   public ResponseEntity<PlanDto> create (@Valid @RequestBody PlanDto dto) {
		   return new ResponseEntity(service.create(dto), HttpStatus.CREATED);
	   }
	   
//^^^^^^^^^^^^^^^^^^^^^^^^PutMapping^^^^^^^^^^^^^^^^^^^^^^^^^^^	   
	   
	   @PutMapping("/{id}")
	   public ResponseEntity<PlanDto> update(
			   @PathVariable int id, @Valid @RequestBody PlanDto dto) {
		   
		   return ResponseEntity.ok(service.update(id, dto));
	   }
	   
//^^^^^^^^^^^^^^^^^^^^^^^^GetMapping^^^^^^^^^^^^^^^^^^^^^^^^^^^		
	   
	   @GetMapping
	   public ResponseEntity<List<PlanDto>> getAll(){
		   return ResponseEntity.ok(service.getAll());
	   }
	   
//^^^^^^^^^^^^^^^^^^^^^^^^GetMapping^^^^^^^^^^^^^^^^^^^^^^^^^^^	
	   
	   @GetMapping("/{id}")
	   public ResponseEntity<PlanDto> getById(@PathVariable int id) {
		   return ResponseEntity.ok(service.getById(id));
	   }
}
