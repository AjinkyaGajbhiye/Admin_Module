package com.demo.app.service;

import java.util.List;

import com.demo.app.dto.PlanDto;

public interface PlanService {

	PlanDto create(PlanDto dto);
    PlanDto update(int id, PlanDto dto);
    List<PlanDto> getAll();
    PlanDto getById(int id);
}
