package com.bpm.EasyClaims.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data

@Table(name = "policyDetails")
public class PolicyDetails {

    @Column(name = "claimId")
    @Id
    private int claimId;

    @Column(name = "policyHolderName")
    private String policyHolderName;
    @Column(name = "policyNumber")
    private int policyNumber;
    @Column(name = "claimType")
    private String claimType;


}
