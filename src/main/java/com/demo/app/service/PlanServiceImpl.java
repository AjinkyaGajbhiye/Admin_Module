package com.demo.app.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.demo.app.dto.PlanDto;
import com.demo.app.entity.Plan;
import com.demo.app.repository.PlanRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlanServiceImpl implements PlanService {

    private final PlanRepository repo;
    private final ModelMapper mapper;

    // ==================== CREATE PLAN ====================
    @Override
    public PlanDto create(PlanDto dto) {

        log.info("Creating Plan with name: {}", dto.getPlanName());

        Plan plan = mapper.map(dto, Plan.class);
        Plan savedPlan = repo.save(plan);

        log.info("Plan created successfully with ID: {}", savedPlan.getId());

        return mapper.map(savedPlan, PlanDto.class);
    }

    // ==================== UPDATE PLAN ====================
    @Override
    public PlanDto update(int id, PlanDto dto) {

        log.info("Updating Plan with ID: {}", id);

        Plan plan = repo.findById(id)
                .orElseThrow(() -> {
                    log.error("Plan not found with ID: {}", id);
                    return new RuntimeException("Plan not found");
                });

        mapper.map(dto, plan);
        Plan updatedPlan = repo.save(plan);

        log.info("Plan updated successfully with ID: {}", updatedPlan.getId());

        return mapper.map(updatedPlan, PlanDto.class);
    }

    // ==================== GET ALL PLANS ====================
    @Override
    public List<PlanDto> getAll() {

        log.info("Fetching all plans");

        List<PlanDto> plans = repo.findAll()
                .stream()
                .map(plan -> mapper.map(plan, PlanDto.class))
                .collect(Collectors.toList());

        log.info("Total plans found: {}", plans.size());

        return plans;
    }

    // ==================== GET PLAN BY ID ====================
    @Override
    public PlanDto getById(int id) {

        log.info("Fetching Plan with ID: {}", id);

        Plan plan = repo.findById(id)
                .orElseThrow(() -> {
                    log.error("Plan not found with ID: {}", id);
                    return new RuntimeException("Plan not found");
                });

        log.info("Plan found with ID: {}", id);

        return mapper.map(plan, PlanDto.class);
    }
}
