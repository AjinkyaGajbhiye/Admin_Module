package com.demo.app.dto;

import com.demo.app.entity.AccountStatus;

import lombok.Data;

@Data
public class CaseWorkerResponseDto {

    private int accountId;

    private String fullName;

    private String mobileNo;

    private String emailId;

    private String accountStatus;
}
