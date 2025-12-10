package com.cityguard.graphql.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Count by type for statistics
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TypeCount {
    private String type;
    private Integer count;
}
