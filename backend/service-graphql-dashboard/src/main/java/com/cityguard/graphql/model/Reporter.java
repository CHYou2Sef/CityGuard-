package com.cityguard.graphql.model;

import lombok.Data;

/**
 * Reporter information model
 * Maps to the Reporter type in schema.graphqls
 */
@Data
public class Reporter {
    private String name;
    private String phone;
    private String email;
}
