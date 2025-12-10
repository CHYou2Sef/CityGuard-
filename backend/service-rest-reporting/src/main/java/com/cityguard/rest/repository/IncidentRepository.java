package com.cityguard.rest.repository;

import com.cityguard.rest.model.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {

    // Find by status
    Page<Incident> findByStatus(IncidentStatus status, Pageable pageable);

    // Find by type
    Page<Incident> findByType(IncidentType type, Pageable pageable);

    // Find by governorate
    Page<Incident> findByGovernorate(Governorate governorate, Pageable pageable);

    // Find by city
    Page<Incident> findByCity(String city, Pageable pageable);

    // Find by priority
    Page<Incident> findByPriority(Priority priority, Pageable pageable);

    // Find by governorate and status
    Page<Incident> findByGovernorateAndStatus(Governorate governorate, IncidentStatus status, Pageable pageable);

    // Find by city and status
    Page<Incident> findByCityAndStatus(String city, IncidentStatus status, Pageable pageable);

    // Count by status
    long countByStatus(IncidentStatus status);

    // Count by governorate
    long countByGovernorate(Governorate governorate);

    // Count by type
    long countByType(IncidentType type);

    // Custom query for statistics
    @Query("SELECT i.governorate, COUNT(i) FROM Incident i GROUP BY i.governorate")
    List<Object[]> countByGovernorateGrouped();

    @Query("SELECT i.type, COUNT(i) FROM Incident i GROUP BY i.type")
    List<Object[]> countByTypeGrouped();

    @Query("SELECT i.status, COUNT(i) FROM Incident i GROUP BY i.status")
    List<Object[]> countByStatusGrouped();
}
