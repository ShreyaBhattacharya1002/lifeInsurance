package com.bpm.EasyClaims.controller;

import com.bpm.EasyClaims.dto.UserDto;
import com.bpm.EasyClaims.entity.PolicyDetails;
import com.bpm.EasyClaims.service.PolicyCreateService;
import io.camunda.zeebe.client.ZeebeClient;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PolicyCreateController {

    @Autowired
    private ZeebeClient zeebeClient;

    @Autowired
    private PolicyCreateService policyCreateService;

    @PostMapping("/addDetails")
    @Operation(summary = "save all details")
    public String addUser(@RequestBody PolicyDetails policyDetails) {
        policyCreateService.saveDetails(policyDetails);
        return "Details added successfully";
    }

    @PostMapping("/startApplication")      // localhost:8081/api/startApplication
    @Operation(summary = "Start Application via message")
    public ResponseEntity<String> startLeaveRequest(@RequestBody UserDto dto) {
        Map<String, Object> variable = new HashMap<>();

        variable.put("claimId", dto.getClaimId());

        zeebeClient.newCreateInstanceCommand()
                .bpmnProcessId("AdjusterEstimateProcess")
                .latestVersion()
                .variables(variable)
                .send()
                .join();

        System.out.println("Process started with claim id : "+dto.getClaimId());

        return ResponseEntity.ok("Process triggered successfully");
    }



}
