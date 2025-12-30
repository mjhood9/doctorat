package org.example.inscriptionsservice.service;


import org.example.inscriptionsservice.enums.CampaignType;
import org.example.inscriptionsservice.model.Campaign;
import org.example.inscriptionsservice.repository.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CampaignService {
    @Autowired
    private CampaignRepository campaignRepository;
    public Campaign createCampaign(Campaign campaign) { return campaignRepository.save(campaign); }
    public Optional<Campaign> findActiveCampaign(CampaignType type) {
        LocalDateTime now = LocalDateTime.now();
        return campaignRepository.findFirstByTypeAndOpeningDateBeforeAndClosingDateAfter(type, now, now);
    }
}