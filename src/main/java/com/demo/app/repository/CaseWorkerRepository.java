package com.demo.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.app.entity.CaseWorker;

@Repository
public interface CaseWorkerRepository extends JpaRepository<CaseWorker, Integer> {

}
