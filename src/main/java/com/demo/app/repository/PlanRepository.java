package com.demo.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.app.entity.Plan;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Integer> {}

