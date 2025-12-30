package org.example.notificationsservices.controller;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jobs")
public class JobLauncherController {

    private static final Logger logger = LoggerFactory.getLogger(JobLauncherController.class);

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job sixYearAlertJob;

    @PostMapping("/run-duration-alert")
    public ResponseEntity<String> runDurationAlertJob() {
        try {
            JobParameters parameters = new JobParametersBuilder()
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();

            jobLauncher.run(sixYearAlertJob, parameters);
            logger.info("Batch job 'sixYearAlertJob' launched successfully.");
            return ResponseEntity.ok("Batch job for duration alerts has been launched.");
        } catch (Exception e) {
            logger.error("Failed to launch batch job 'sixYearAlertJob'", e);
            return ResponseEntity.status(500).body("Failed to launch batch job.");
        }
    }
}