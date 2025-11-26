package com.ragir.assignment.service;

import com.ragir.assignment.dto.OrganizerDTOs;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrganizerService {
    OrganizerDTOs.OrganizerResponse createOrganizer(OrganizerDTOs.CreateOrganizerRequest request);
    OrganizerDTOs.OrganizerResponse getOrganizer(Long id);
    Page<OrganizerDTOs.OrganizerSummary> searchOrganizers(String query, Pageable pageable);
}
