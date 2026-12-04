package com.bpm.EasyClaims.worker;

import com.bpm.EasyClaims.entity.PolicyDetails;
import com.bpm.EasyClaims.repository.PolicyCreateRepository;
import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Map;

@Component
public class PolicyCreateWorker {

    @Autowired
    private PolicyCreateRepository policyCreateRepository;
/*
    @JobWorker(type = "validateDetails")
    public void handleValidateDetails(ActivatedJob activatedJob, JobClient jobClient) {
        Map<String, Object> variables = activatedJob.getVariablesAsMap();

        Integer applicationNo = (Integer) variables.get("applicationNo");
        String userName = (String) variables.get("userName");
        Integer userAge = (Integer) variables.get("userAge");
        String gender = (String) variables.get("gender");
        String dobStr = (String) variables.get("dob");
        Integer mobileNo = (Integer) variables.get("mobileNo");

        boolean isValid = userName != null && !userName.isBlank()
                && userAge != null
                && gender != null && !gender.isBlank()
                && dobStr != null && !dobStr.isBlank()
                && mobileNo != null;

        if (isValid) {
            LocalDate dob = LocalDate.parse(dobStr);

            PolicyDetails user = new PolicyDetails(applicationNo,userName, userAge, gender, dob, mobileNo);
            policyCreateRepository.save(user);
        }

        jobClient.newCompleteCommand(activatedJob.getKey())
                .variables(Map.of("isValid", isValid))
                .send()
                .join();
    }
 */

    @JobWorker(type = "policyExpired")
    public void handlePolicyExpired(ActivatedJob job, JobClient client) {
        System.out.println("Policy Expired");
    }
}
