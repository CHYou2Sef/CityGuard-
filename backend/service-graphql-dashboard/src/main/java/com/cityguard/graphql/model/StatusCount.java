package com.cityguard.graphql.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Count by status for statistics
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatusCount {
    private String status;
    private Integer count;
}
