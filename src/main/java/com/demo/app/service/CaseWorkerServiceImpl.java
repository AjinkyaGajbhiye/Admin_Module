package com.demo.app.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.app.dto.CaseWorkerRequestDto;
import com.demo.app.dto.CaseWorkerResponseDto;
import com.demo.app.entity.AccountStatus;
import com.demo.app.entity.CaseWorker;
import com.demo.app.repository.CaseWorkerRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CaseWorkerServiceImpl implements CaseWorkerService {

    private final CaseWorkerRepository repo;
    private final ModelMapper mapper;
    private final PasswordEncoder encoder;

    // ======================= CREATE =======================
    @Override
    public CaseWorkerResponseDto createCaseWorker(@Valid CaseWorkerRequestDto dto) {

        log.info("Request received to create CaseWorker with email: {}", dto.getEmailId());

        CaseWorker cw = mapper.map(dto, CaseWorker.class);
        cw.setPassword(encoder.encode(dto.getPassword()));
        cw.setAccountStatus(String.valueOf(AccountStatus.INACTIVE));
        cw.setCreatedDate(LocalDate.now());

        CaseWorker saved = repo.save(cw);

        log.info("CaseWorker created successfully with ID: {}", saved.getAccountId());

        return mapper.map(saved, CaseWorkerResponseDto.class);
    }

    // ======================= GET ALL =======================
    @Override
    public List<CaseWorkerResponseDto> getAll() {

        log.info("Fetching all CaseWorkers");

        List<CaseWorkerResponseDto> list = repo.findAll()
                .stream()
                .map(cw -> mapper.map(cw, CaseWorkerResponseDto.class))
                .collect(Collectors.toList());

        log.info("Total CaseWorkers found: {}", list.size());

        return list;
    }

    // ======================= GET BY ID =======================
    @Override
    public CaseWorkerResponseDto getById(int id) {

        log.info("Fetching CaseWorker with ID: {}", id);

        CaseWorker cw = repo.findById(id)
                .orElseThrow(() -> {
                    log.error("CaseWorker not found with ID: {}", id);
                    return new RuntimeException("CaseWorker Not Found");
                });

        log.info("CaseWorker found with ID: {}", id);

        return mapper.map(cw, CaseWorkerResponseDto.class);
    }

    // ======================= UPDATE =======================
    @Override
    public CaseWorkerResponseDto updateCaseWorker(int id, @Valid CaseWorkerRequestDto dto) {

        log.info("Updating CaseWorker with ID: {}", id);

        CaseWorker cw = repo.findById(id)
                .orElseThrow(() -> {
                    log.error("CaseWorker not found for update with ID: {}", id);
                    return new RuntimeException("CaseWorker Not Found");
                });

        mapper.map(dto, cw);
        cw.setUpdatedDate(LocalDate.now());

        CaseWorker updated = repo.save(cw);

        log.info("CaseWorker updated successfully with ID: {}", updated.getAccountId());

        return mapper.map(updated, CaseWorkerResponseDto.class);
    }

    // ======================= UPDATE STATUS =======================
    @Override
    public void updateStatus(int id, String status) {

        log.info("Updating status of CaseWorker ID: {} to {}", id, status);

        CaseWorker cw = repo.findById(id)
                .orElseThrow(() -> {
                    log.error("CaseWorker not found while updating status, ID: {}", id);
                    return new RuntimeException("CaseWorker not found");
                });

        cw.setAccountStatus(String.valueOf(AccountStatus.INACTIVE));
        repo.save(cw);

        log.info("CaseWorker status updated successfully for ID: {}", id);
    }

    // ======================= DELETE =======================
    @Override
    public void delete(int id) {

        log.warn("Deleting CaseWorker with ID: {}", id);

        repo.deleteById(id);

        log.warn("CaseWorker deleted successfully with ID: {}", id);
    }
}
