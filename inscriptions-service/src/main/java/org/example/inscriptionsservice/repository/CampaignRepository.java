package org.example.inscriptionsservice.repository;


import org.example.inscriptionsservice.model.Campaign;
import org.example.inscriptionsservice.enums.CampaignType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.Optional;
public interface CampaignRepository extends JpaRepository<Campaign, Integer> {
    Optional<Campaign> findFirstByTypeAndOpeningDateBeforeAndClosingDateAfter(CampaignType type, LocalDateTime now, LocalDateTime now1);
}