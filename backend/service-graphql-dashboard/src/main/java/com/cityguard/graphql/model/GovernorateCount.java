package com.cityguard.graphql.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Count by governorate for statistics
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GovernorateCount {
    private String governorate;
    private Integer count;
}
