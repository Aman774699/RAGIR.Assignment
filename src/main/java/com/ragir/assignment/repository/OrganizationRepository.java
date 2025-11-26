package com.ragir.assignment.repository;

import com.ragir.assignment.entity.Organization;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    Optional<Organization> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("SELECT o FROM Organization o WHERE " +
            "(:query IS NULL OR :query = '' OR " +
            "LOWER(o.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(o.email) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "o.phone LIKE CONCAT('%', :query, '%'))")
    Page<Organization> searchOrganizers(@Param("query") String query, Pageable pageable);

    // To find the latest organizer code for generation logic
    Optional<Organization> findTopByOrderByIdDesc();
}
