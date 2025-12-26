package com.demo.app.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "case_worker_account")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaseWorker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int accountId;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, length = 15)
    private String mobileNo;

    @Column(nullable = false, unique = true)
    private String emailId;

    @Column(nullable = false)
    private String password;

    private LocalDate birthDate;

    private String gender;

    @Column(unique = true)
    private String ssnNo;

   // @Enumerated(EnumType.STRING)
    private String accountStatus;

    private LocalDate createdDate;

    private LocalDate updatedDate;
}
