package com.cityguard.soap;

import com.cityguard.soap.model.ZoningEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZoningRepository extends JpaRepository<ZoningEntity, String> {
}
