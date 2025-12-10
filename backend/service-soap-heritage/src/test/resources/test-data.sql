-- Test Data for Zoning Service
-- This file contains comprehensive test data for SOAP-UI testing

-- Clear existing data (optional - comment out if you want to keep existing data)
-- DELETE FROM zoning_info;

-- Test Case 1: Residential zones (low risk)
INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-001',
        'RESIDENTIAL',
        2020,
        false,
        false
    );

INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-002',
        'RESIDENTIAL',
        2015,
        false,
        true
    );

-- Test Case 2: Industrial zones (high risk)
INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-003',
        'INDUSTRIAL_HEAVY',
        1985,
        true,
        true
    );

INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-004',
        'INDUSTRIAL_LIGHT',
        2010,
        true,
        false
    );

-- Test Case 3: Historical zones
INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-005',
        'HISTORICAL',
        1850,
        true,
        false
    );

INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-006',
        'HISTORICAL',
        1920,
        false,
        true
    );

-- Test Case 4: Commercial zones
INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-007',
        'COMMERCIAL',
        2018,
        false,
        false
    );

INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-008',
        'COMMERCIAL',
        1995,
        true,
        false
    );

-- Test Case 5: Edge cases
-- Very old construction
INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-009',
        'HISTORICAL',
        1700,
        true,
        true
    );

-- Very recent construction
INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-010',
        'RESIDENTIAL',
        2024,
        false,
        false
    );

-- Test Case 6: All risks true
INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-011',
        'INDUSTRIAL_HEAVY',
        1975,
        true,
        true
    );

-- Test Case 7: All risks false
INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-012',
        'RESIDENTIAL',
        2022,
        false,
        false
    );

-- Test Case 8: Mixed zones for comprehensive testing
INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-013',
        'AGRICULTURAL',
        2000,
        false,
        true
    );

INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-014',
        'MIXED_USE',
        2019,
        true,
        false
    );

INSERT INTO
    zoning_info (
        location_id,
        zone_type,
        construction_year,
        flammable_db_risk,
        flood_risk
    )
VALUES (
        'LOC-015',
        'PUBLIC_FACILITY',
        2012,
        false,
        false
    );