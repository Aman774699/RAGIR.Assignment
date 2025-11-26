package com.ragir.assignment.controller;

import com.ragir.assignment.dto.OrganizerDTOs;
import com.ragir.assignment.service.OrganizerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/organizers")
@RequiredArgsConstructor
public class OrganizerController {

    private final OrganizerService organizerService;

    @PostMapping
    public ResponseEntity<OrganizerDTOs.OrganizerResponse> createOrganizer(
            @Valid @RequestBody OrganizerDTOs.CreateOrganizerRequest request) {
        OrganizerDTOs.OrganizerResponse response = organizerService.createOrganizer(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrganizerDTOs.OrganizerResponse> getOrganizer(@PathVariable Long id) {
        OrganizerDTOs.OrganizerResponse response = organizerService.getOrganizer(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<OrganizerDTOs.OrganizerSummary>> searchOrganizers(
            @RequestParam(required = false) String query,
            @PageableDefault(sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrganizerDTOs.OrganizerSummary> response = organizerService.searchOrganizers(query, pageable);
        return ResponseEntity.ok(response);
    }
}
