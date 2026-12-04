package com.bpm.EasyClaims.service;


import com.bpm.EasyClaims.dto.UserDto;
import com.bpm.EasyClaims.entity.PolicyDetails;
import com.bpm.EasyClaims.repository.PolicyCreateRepository;
import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PolicyCreateService {

    @Autowired
    private ZeebeClient zeebeClient;

    @Autowired
    private PolicyCreateRepository policyCreateRepository;

//    public void startPolicyCreateProcess(UserDto userDto) {
//        zeebeClient.newCreateInstanceCommand()
//                .bpmnProcessId("AdjusterEstimateProcess")
//                .latestVersion()
//                .variables(userDto)
//                .send()
//                .join();
//    }

    public PolicyDetails saveDetails(PolicyDetails policyDetails) {
        return policyCreateRepository.save(policyDetails);
    }
}
