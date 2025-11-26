package com.ragir.assignment.service;

import com.ragir.assignment.dto.OrganizerDTOs;
import com.ragir.assignment.entity.Organization;
import com.ragir.assignment.repository.OrganizationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrganizerServiceImpl implements OrganizerService {

    private final OrganizationRepository organizationRepository;

    @Override
    @Transactional
    public OrganizerDTOs.OrganizerResponse createOrganizer(OrganizerDTOs.CreateOrganizerRequest request) {
        if (organizationRepository.existsByEmail(request.getEmail())) {
            throw new DataIntegrityViolationException("Email already exists: " + request.getEmail());
        }

        String organizerCode = generateOrganizerCode();

        Organization organization = Organization.builder()
                .organizerCode(organizerCode)
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .businessType(request.getBusinessType())
                .status(Organization.Status.ACTIVE)
                .build();

        Organization savedOrg = organizationRepository.save(organization);
        return mapToResponse(savedOrg);
    }

    @Override
    @Transactional(readOnly = true)
    public OrganizerDTOs.OrganizerResponse getOrganizer(Long id) {
        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Organizer not found with id: " + id));
        return mapToResponse(organization);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrganizerDTOs.OrganizerSummary> searchOrganizers(String query, Pageable pageable) {
        return organizationRepository.searchOrganizers(query, pageable)
                .map(this::mapToSummary);
    }

    private String generateOrganizerCode() {
        // Simple logic: Get last ID (or count) and increment.
        // Note: In a high-concurrency distributed system, this might need a sequence table or UUID.
        // For this assignment, we'll fetch the latest ID.
        return organizationRepository.findTopByOrderByIdDesc()
                .map(org -> {
                    String lastCode = org.getOrganizerCode();
                    // Assuming format ORGxxxxx
                    try {
                        int number = Integer.parseInt(lastCode.substring(3));
                        return String.format("ORG%05d", number + 1);
                    } catch (NumberFormatException | IndexOutOfBoundsException e) {
                        // Fallback if format is broken
                        return "ORG" + System.currentTimeMillis();
                    }
                })
                .orElse("ORG00001");
    }

    private OrganizerDTOs.OrganizerResponse mapToResponse(Organization org) {
        return OrganizerDTOs.OrganizerResponse.builder()
                .id(org.getId())
                .organizerCode(org.getOrganizerCode())
                .name(org.getName())
                .email(org.getEmail())
                .phone(org.getPhone())
                .businessType(org.getBusinessType())
                .status(org.getStatus())
                .createdAt(org.getCreatedAt())
                .updatedAt(org.getUpdatedAt())
                .build();
    }

    private OrganizerDTOs.OrganizerSummary mapToSummary(Organization org) {
        return OrganizerDTOs.OrganizerSummary.builder()
                .id(org.getId())
                .organizerCode(org.getOrganizerCode())
                .name(org.getName())
                .build();
    }
}
