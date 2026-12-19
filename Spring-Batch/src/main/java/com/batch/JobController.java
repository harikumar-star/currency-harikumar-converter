package com.batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JobController {

    private final JobLauncher jobLauncher;
    private final Job importUserJob;

    public JobController(JobLauncher jobLauncher, Job importUserJob) {
        this.jobLauncher = jobLauncher;
        this.importUserJob = importUserJob;
    }
//http://localhost:8081/run-job?runId=100
    @GetMapping("/run-job")
    public String runJob(@RequestParam Long runId) throws Exception {

        JobParameters params = new JobParametersBuilder()
                .addLong("run.id", runId)
                .toJobParameters();

        JobExecution execution =
                jobLauncher.run(importUserJob, params);

        return "Job Execution ID: " + execution.getId()
                + ", Job Instance ID: "
                + execution.getJobInstance().getInstanceId()
                + ", Status: " + execution.getStatus();
    }
}
