package org.example.notificationsservices.batch;



import org.example.notificationsservices.client.UserServiceClient;
import org.example.notificationsservices.Service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.List;

@Configuration
public class DoctorateDurationAlertConfig {

    private static final Logger logger = LoggerFactory.getLogger(DoctorateDurationAlertConfig.class);



    // Ce "reader" trouve les doctorants qui approchent la limite de 6 ans.
    // Dans un vrai projet, ce reader appellerait l'inscription-service via un FeignClient.
    @Bean
    public ItemReader<Long> sixYearAlertReader() {
        return new ItemReader<Long>() {
            private List<Long> doctorantIds;
            private int nextIndex = 0;

            @Override
            public Long read() {
                if (doctorantIds == null) {
                    // TODO: Implémenter la logique réelle ici.
                    // Exemple: List<Long> doctorantIds = inscriptionServiceClient.findDoctorantsApproachingSixYearLimit();
                    // Pour l'exemple, on utilise une liste statique.
                    doctorantIds = List.of(123L, 456L);
                    logger.info("Batch job will process {} doctorants.", doctorantIds.size());
                }
                if (nextIndex < doctorantIds.size()) {
                    return doctorantIds.get(nextIndex++);
                }
                return null; // Fin de la lecture
            }
        };
    }

    // Le "writer" envoie l'email d'alerte à chaque doctorant.
    @Bean
    public ItemWriter<Long> sixYearAlertWriter(UserServiceClient userServiceClient, EmailService emailService) {
        return doctorantIds -> {
            for (Long doctorantId : doctorantIds) {
                try {
                    String doctorantEmail = userServiceClient.getUserEmailById(doctorantId);
                    emailService.sendEmail(
                            doctorantEmail,
                            "Alerte : Durée de doctorat",
                            "Votre doctorat approche la durée maximale de 6 ans. Veuillez contacter le secrétariat du Pôle d’Études Doctorales."
                    );
                    logger.info("Alert email sent to doctorant ID: {}", doctorantId);
                } catch (Exception e) {
                    logger.error("Failed to send alert email to doctorant ID: {}", doctorantId, e);
                }
            }
        };
    }

    @Bean
    public Job sixYearAlertJob(JobRepository jobRepository, Step step1) {
        return new JobBuilder("sixYearAlertJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(step1)
                .build();
    }

    @Bean
    public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager, ItemReader<Long> reader, ItemWriter<Long> writer) {
        return new StepBuilder("step1", jobRepository)
                .<Long, Long>chunk(10, transactionManager) // Traite les doctorants par lots de 10
                .reader(reader)
                .writer(writer)
                .build();
    }
}