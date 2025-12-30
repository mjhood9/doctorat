package org.example.inscriptionsservice.repository;


import org.example.inscriptionsservice.model.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
    Optional<Inscription> findByUserId(Long userId);
    Optional<Inscription> findByUserIdAndCampaignId(Long userId, Integer campaignId);
}