package com.demo.app.service;

import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import com.demo.app.dto.CaseWorkerRequestDto;
import com.demo.app.dto.CaseWorkerResponseDto;

public interface CaseWorkerService {

	CaseWorkerResponseDto createCaseWorker(@Valid CaseWorkerRequestDto dto);
	
    List<CaseWorkerResponseDto> getAll();

    CaseWorkerResponseDto getById(int id);

	CaseWorkerResponseDto updateCaseWorker(int id, @Valid CaseWorkerRequestDto dto);

	void updateStatus(int id, String status);

	void delete(int id);

	


}
