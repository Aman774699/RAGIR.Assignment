package com.ragir.assignment.service;

import com.ragir.assignment.dto.OrganizerDTOs;
import com.ragir.assignment.entity.Organization;
import com.ragir.assignment.repository.OrganizationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class OrganizerServiceImplTest {

    @Mock
    private OrganizationRepository organizationRepository;

    @InjectMocks
    private OrganizerServiceImpl organizerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createOrganizer_Success() {
        OrganizerDTOs.CreateOrganizerRequest request = OrganizerDTOs.CreateOrganizerRequest.builder()
                .name("Test Org")
                .email("test@example.com")
                .phone("1234567890")
                .businessType("Tech")
                .build();

        Organization savedOrg = Organization.builder()
                .id(1L)
                .organizerCode("ORG00001")
                .name("Test Org")
                .email("test@example.com")
                .phone("1234567890")
                .businessType("Tech")
                .status(Organization.Status.ACTIVE)
                .build();

        when(organizationRepository.existsByEmail(any())).thenReturn(false);
        when(organizationRepository.findTopByOrderByIdDesc()).thenReturn(Optional.empty());
        when(organizationRepository.save(any(Organization.class))).thenReturn(savedOrg);

        OrganizerDTOs.OrganizerResponse response = organizerService.createOrganizer(request);

        assertNotNull(response);
        assertEquals("ORG00001", response.getOrganizerCode());
        assertEquals("Test Org", response.getName());
        verify(organizationRepository, times(1)).save(any(Organization.class));
    }

    @Test
    void getOrganizer_Success() {
        Organization org = Organization.builder()
                .id(1L)
                .organizerCode("ORG00001")
                .name("Test Org")
                .build();

        when(organizationRepository.findById(1L)).thenReturn(Optional.of(org));

        OrganizerDTOs.OrganizerResponse response = organizerService.getOrganizer(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
    }

    @Test
    void searchOrganizers_Success() {
        Organization org = Organization.builder()
                .id(1L)
                .organizerCode("ORG00001")
                .name("Test Org")
                .build();

        Page<Organization> page = new PageImpl<>(Collections.singletonList(org));
        when(organizationRepository.searchOrganizers(any(), any())).thenReturn(page);

        Page<OrganizerDTOs.OrganizerSummary> result = organizerService.searchOrganizers("Test", PageRequest.of(0, 10));

        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        assertEquals("Test Org", result.getContent().get(0).getName());
    }
}
